package com.bookstore.service.impl;

import com.bookstore.dto.request.BookAssistantRequest;
import com.bookstore.dto.response.AssistantBookResponse;
import com.bookstore.dto.response.BookAssistantResponse;
import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.service.BookAssistantService;
import com.bookstore.util.PriceUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class BookAssistantServiceImpl implements BookAssistantService {

    private final BookRepository bookRepository;
    private final ObjectMapper objectMapper;

    @Value("${app.ai.groq.api-key:}")
    private String groqApiKey;

    @Value("${app.ai.groq.model:openai/gpt-oss-120b}")
    private String groqModel;

    @Value("${app.ai.groq.url:https://api.groq.com/openai/v1/chat/completions}")
    private String groqUrl;

    @Override
    @Transactional(readOnly = true)
    public BookAssistantResponse recommend(BookAssistantRequest request) {
        String preference = request.getPreference().trim();
        List<Book> catalog = bookRepository.findByActiveTrue(PageRequest.of(
                0,
                40,
                Sort.by(Sort.Order.desc("averageRating"), Sort.Order.desc("reviewCount"), Sort.Order.asc("title"))
        )).getContent();

        if (catalog.isEmpty()) {
            return BookAssistantResponse.builder()
                    .message("No active books are available in the catalog right now.")
                    .aiPowered(false)
                    .recommendations(List.of())
                    .build();
        }

        if (groqApiKey == null || groqApiKey.isBlank()) {
            return localRecommendations(preference, catalog, "Here are catalog-based picks from your live bookstore data. Set GROQ_API_KEY to enable AI reasoning.");
        }

        try {
            BookAssistantResponse response = groqRecommendations(preference, catalog);
            if (!response.getRecommendations().isEmpty()) {
                return response;
            }
        } catch (RuntimeException ignored) {
            // Fall back to deterministic catalog matching if the AI provider is unavailable.
        }

        return localRecommendations(preference, catalog, "AI matching is unavailable, so these are catalog-based picks.");
    }

    private BookAssistantResponse groqRecommendations(String preference, List<Book> catalog) {
        String catalogText = catalog.stream()
                .map(this::catalogLine)
                .reduce((left, right) -> left + "\n" + right)
                .orElse("");
        String prompt = """
                User preference: %s

                Recommend up to 5 books from this catalog only. Return valid JSON only, no markdown.
                Shape: [{"bookId":1,"reason":"Short reason tied to the user's preference"}]

                Catalog:
                %s
                """.formatted(preference, catalogText);

        Map<String, Object> body = Map.of(
                "model", groqModel,
                "messages", List.of(
                        Map.of("role", "system", "content", "You are a bookstore preference assistant. Recommend only listed catalog books."),
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.4
        );

        JsonNode response = RestClient.create()
                .post()
                .uri(groqUrl)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + groqApiKey)
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(JsonNode.class);

        String content = response.path("choices").path(0).path("message").path("content").asText("[]");
        JsonNode parsed;
        try {
            parsed = objectMapper.readTree(extractJsonArray(content));
        } catch (JsonProcessingException ex) {
            parsed = objectMapper.createArrayNode();
        }
        Map<Long, String> reasons = new HashMap<>();
        List<Long> ids = new ArrayList<>();
        for (JsonNode item : parsed) {
            long bookId = item.path("bookId").asLong();
            if (bookId > 0 && !ids.contains(bookId)) {
                ids.add(bookId);
                reasons.put(bookId, item.path("reason").asText("Recommended for your preference."));
            }
        }

        return BookAssistantResponse.builder()
                .message("AI picked these books from the live catalog.")
                .aiPowered(true)
                .recommendations(toResponses(catalog, ids, reasons))
                .build();
    }

    private BookAssistantResponse localRecommendations(String preference, List<Book> catalog, String message) {
        Set<String> tokens = tokens(preference);
        Integer maxBudget = maxBudget(preference);
        Map<Long, String> reasons = new HashMap<>();
        List<Long> ids = catalog.stream()
                .sorted(Comparator.comparingInt((Book book) -> score(book, tokens, maxBudget)).reversed()
                        .thenComparing(Book::getAverageRating, Comparator.nullsLast(Comparator.reverseOrder()))
                        .thenComparing(Book::getReviewCount, Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(5)
                .map(book -> {
                    reasons.put(book.getBookId(), localReason(book, tokens));
                    return book.getBookId();
                })
                .toList();

        return BookAssistantResponse.builder()
                .message(message)
                .aiPowered(false)
                .recommendations(toResponses(catalog, ids, reasons))
                .build();
    }

    private List<AssistantBookResponse> toResponses(List<Book> catalog, List<Long> ids, Map<Long, String> reasons) {
        Map<Long, Book> byId = new HashMap<>();
        for (Book book : catalog) {
            byId.put(book.getBookId(), book);
        }
        return ids.stream()
                .map(byId::get)
                .filter(book -> book != null)
                .map(book -> AssistantBookResponse.builder()
                        .bookId(book.getBookId())
                        .title(book.getTitle())
                        .author(book.getAuthor())
                        .categoryName(book.getCategory().getCategoryName())
                        .price(book.getPrice())
                        .discountedPrice(PriceUtil.discountedPrice(book.getPrice(), book.getDiscountPercent()))
                        .imageUrl(book.getImageUrl())
                        .reason(reasons.getOrDefault(book.getBookId(), "Recommended for your reading preference."))
                        .build())
                .toList();
    }

    private String catalogLine(Book book) {
        String description = book.getDescription() == null ? "" : book.getDescription();
        if (description.length() > 180) {
            description = description.substring(0, 180);
        }
        return "ID %d | %s by %s | %s | price %s | rating %s | %s".formatted(
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory().getCategoryName(),
                book.getPrice(),
                book.getAverageRating(),
                description
        );
    }

    private String extractJsonArray(String content) {
        int start = content.indexOf('[');
        int end = content.lastIndexOf(']');
        if (start < 0 || end < start) {
            return "[]";
        }
        return content.substring(start, end + 1);
    }

    private Set<String> tokens(String preference) {
        Set<String> result = new HashSet<>();
        for (String token : preference.toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
            if (token.length() >= 3) {
                result.add(token);
            }
        }
        if (result.contains("fantasy")) {
            result.addAll(List.of("harry", "potter", "hobbit", "ring", "magic", "wizard"));
        }
        if (result.contains("motivation") || result.contains("motivational")) {
            result.addAll(List.of("habit", "habits", "mindset", "success"));
        }
        if (result.contains("business")) {
            result.addAll(List.of("startup", "lean", "money", "rich", "habit"));
        }
        if (result.contains("kids") || result.contains("children")) {
            result.addAll(List.of("child", "children", "young", "little"));
        }
        if (result.contains("romance")) {
            result.addAll(List.of("love", "pride"));
        }
        return result;
    }

    private int score(Book book, Set<String> tokens, Integer maxBudget) {
        String title = normalized(book.getTitle());
        String author = normalized(book.getAuthor());
        String category = normalized(book.getCategory().getCategoryName());
        String haystack = normalized(book.getTitle() + " " + book.getAuthor() + " " + nullSafe(book.getPublisher()) + " "
                + book.getCategory().getCategoryName() + " " + nullSafe(book.getDescription()) + " " + nullSafe(book.getLanguage()));
        int score = 0;
        for (String token : tokens) {
            String word = " " + token + " ";
            if (title.contains(word)) {
                score += 12;
            } else if (author.contains(word) || category.contains(word)) {
                score += 8;
            } else if (haystack.contains(word)) {
                score += 4;
            }
        }
        if (maxBudget != null) {
            int price = PriceUtil.discountedPrice(book.getPrice(), book.getDiscountPercent()).intValue();
            score += price <= maxBudget ? 6 : -8;
        }
        if (book.getAverageRating() != null) {
            score += book.getAverageRating().intValue();
        }
        return score;
    }

    private String localReason(Book book, Set<String> tokens) {
        for (String token : tokens) {
            String combined = normalized(book.getTitle() + " " + book.getAuthor() + " " + book.getCategory().getCategoryName());
            if (combined.contains(" " + token + " ")) {
                return "Matches your interest in \"" + token + "\" and is highly rated in the catalog.";
            }
        }
        return "A strong catalog pick based on rating, popularity, and availability.";
    }

    private String nullSafe(String value) {
        return value == null ? "" : value;
    }

    private String normalized(String value) {
        return " " + nullSafe(value).toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", " ").trim() + " ";
    }

    private Integer maxBudget(String preference) {
        Matcher matcher = Pattern.compile("(?:under|below|less than|within|budget)\\s*(?:rs\\.?|inr|₹)?\\s*(\\d{2,5})", Pattern.CASE_INSENSITIVE)
                .matcher(preference);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return null;
    }
}

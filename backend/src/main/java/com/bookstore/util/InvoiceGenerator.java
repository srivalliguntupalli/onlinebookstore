package com.bookstore.util;

import com.bookstore.entity.Order;
import com.bookstore.entity.OrderItem;

import java.util.stream.Collectors;

public final class InvoiceGenerator {

    private InvoiceGenerator() {
    }

    public static String generateTextInvoice(Order order) {
        String items = order.getOrderItems().stream()
                .map(InvoiceGenerator::formatItem)
                .collect(Collectors.joining(System.lineSeparator()));
        return """
                Online Book Store Invoice
                Order Number: %s
                Customer: %s
                Phone: %s
                Status: %s

                Items:
                %s

                Subtotal: %s
                Tax: %s
                Discount: %s
                Shipping: %s
                Grand Total: %s
                """.formatted(
                order.getOrderNumber(),
                order.getShippingFullName(),
                order.getShippingPhoneNumber(),
                order.getOrderStatus(),
                items,
                order.getSubtotal(),
                order.getTaxAmount(),
                order.getDiscountAmount(),
                order.getShippingAmount(),
                order.getGrandTotal()
        );
    }

    private static String formatItem(OrderItem item) {
        return "- %s by %s x %d = %s".formatted(
                item.getBookTitle(),
                item.getBookAuthor(),
                item.getQuantity(),
                item.getLineTotal()
        );
    }
}

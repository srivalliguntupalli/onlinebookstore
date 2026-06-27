package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CategoryResponse {

    private Long categoryId;
    private Long parentCategoryId;
    private String categoryName;
    private String slug;
    private String description;
    private Boolean active;
}

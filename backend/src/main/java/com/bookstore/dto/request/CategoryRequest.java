package com.bookstore.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest {

    private Long parentCategoryId;

    @NotBlank
    @Size(max = 120)
    private String categoryName;

    @Size(max = 2000)
    private String description;

    private Boolean active = true;
}

package com.ndhn.toystore.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class NewsDTO {
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 2, max = 200, message = "Tiêu đề phải từ 2 đến 200 ký tự")
    private String title;

    @NotBlank(message = "Nội dung không được để trống")
    @Size(min = 10, message = "Nội dung ít nhất 10 ký tự")
    private String content;

    private String thumbnail;

    @Size(max = 200, message = "SEO Title không quá 200 ký tự")
    private String seoTitle;

    @Size(max = 500, message = "SEO Description không quá 500 ký tự")
    private String seoDescription;

    @Size(max = 200, message = "SEO Keywords không quá 200 ký tự")
    private String seoKeywords;

    private boolean published = false;
    private Integer viewCount = 0;

    private Long categoryId;
    private String categoryName;
}
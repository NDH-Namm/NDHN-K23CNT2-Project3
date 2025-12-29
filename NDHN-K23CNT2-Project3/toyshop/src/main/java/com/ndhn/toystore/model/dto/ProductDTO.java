package com.ndhn.toystore.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductDTO {
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 2, max = 200, message = "Tên sản phẩm phải từ 2 đến 200 ký tự")
    private String name;

    @Size(max = 2000, message = "Mô tả không quá 2000 ký tự")
    private String description;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Giá phải lớn hơn 0")
    @DecimalMax(value = "1000000000", message = "Giá không được vượt quá 1,000,000,000")
    private BigDecimal price;

    @DecimalMin(value = "0.0", message = "Giá giảm không được âm")
    private BigDecimal discountPrice;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0, message = "Số lượng không được âm")
    @Max(value = 10000, message = "Số lượng không được vượt quá 10000")
    private Integer quantity;

    @Size(max = 50, message = "SKU không quá 50 ký tự")
    private String sku;

    @Size(max = 100, message = "Thương hiệu không quá 100 ký tự")
    private String brand;

    @Size(max = 50, message = "Độ tuổi không quá 50 ký tự")
    private String ageRange;

    private String mainImage;

    private boolean active = true;

    @NotNull(message = "Danh mục không được để trống")
    private Long categoryId;

    private String categoryName;
}
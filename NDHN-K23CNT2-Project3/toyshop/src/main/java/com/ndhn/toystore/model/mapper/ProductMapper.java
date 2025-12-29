package com.ndhn.toystore.model.mapper;

import com.ndhn.toystore.model.dto.ProductDTO;
import com.ndhn.toystore.model.entities.Category;
import com.ndhn.toystore.model.entities.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    public ProductDTO toDTO(Product product) {
        if (product == null) {
            return null;
        }

        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setQuantity(product.getQuantity());
        dto.setSku(product.getSku());
        dto.setBrand(product.getBrand());
        dto.setAgeRange(product.getAgeRange());
        dto.setMainImage(product.getMainImage());
        dto.setActive(product.isActive());

        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
            dto.setCategoryName(product.getCategory().getName());
        }

        return dto;
    }

    public Product toEntity(ProductDTO dto, Category category) {
        if (dto == null) {
            return null;
        }

        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .discountPrice(dto.getDiscountPrice())
                .quantity(dto.getQuantity())
                .sku(dto.getSku())
                .brand(dto.getBrand())
                .ageRange(dto.getAgeRange())
                .mainImage(dto.getMainImage())
                .active(dto.isActive())
                .category(category)
                .build();
    }

    public void updateEntity(Product product, ProductDTO dto, Category category) {
        if (dto == null || product == null) {
            return;
        }

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setDiscountPrice(dto.getDiscountPrice());
        product.setQuantity(dto.getQuantity());
        product.setSku(dto.getSku());
        product.setBrand(dto.getBrand());
        product.setAgeRange(dto.getAgeRange());
        product.setMainImage(dto.getMainImage());
        product.setActive(dto.isActive());

        if (category != null) {
            product.setCategory(category);
        }
    }
}
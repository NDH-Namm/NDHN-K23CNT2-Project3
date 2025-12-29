package com.ndhn.toystore.service;

import com.ndhn.toystore.model.dto.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    // Basic CRUD operations
    List<ProductDTO> findAll();
    Page<ProductDTO> findAll(Pageable pageable);
    ProductDTO findById(Long id);
    ProductDTO findByName(String name);
    ProductDTO save(ProductDTO productDTO);
    ProductDTO update(Long id, ProductDTO productDTO);
    void delete(Long id);

    // Additional operations
    List<ProductDTO> findByActive(boolean active);
    Page<ProductDTO> findByActive(boolean active, Pageable pageable);
    List<ProductDTO> findByCategoryId(Long categoryId);
    List<ProductDTO> searchByName(String keyword);
    Page<ProductDTO> searchByNameAndActive(String keyword, boolean active, Pageable pageable);
    List<ProductDTO> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
    List<ProductDTO> findByCategoryAndPriceRange(Long categoryId, BigDecimal minPrice, BigDecimal maxPrice);
    List<ProductDTO> findLowStockProducts(Integer threshold);

    // Statistics
    long countAllProducts();
    long countActiveProducts();
    long countByCategoryId(Long categoryId);
}
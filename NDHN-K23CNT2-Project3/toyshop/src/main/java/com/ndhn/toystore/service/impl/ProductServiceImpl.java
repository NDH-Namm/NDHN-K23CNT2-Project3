package com.ndhn.toystore.service.impl;

import com.ndhn.toystore.model.dto.ProductDTO;
import com.ndhn.toystore.model.entities.Category;
import com.ndhn.toystore.model.entities.Product;
import com.ndhn.toystore.model.mapper.ProductMapper;
import com.ndhn.toystore.repository.CategoryRepository;
import com.ndhn.toystore.repository.ProductRepository;
import com.ndhn.toystore.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findAll() {
        try {
            List<Product> products = productRepository.findAll();
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all products", e);
            throw new RuntimeException("Lỗi khi lấy danh sách sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductDTO> findAll(Pageable pageable) {
        try {
            Page<Product> products = productRepository.findAll(pageable);
            return products.map(productMapper::toDTO);
        } catch (Exception e) {
            log.error("Error finding all products with pagination", e);
            throw new RuntimeException("Lỗi khi lấy danh sách sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        try {
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với ID: " + id));
            return productMapper.toDTO(product);
        } catch (Exception e) {
            log.error("Error finding product by id: {}", id, e);
            throw new RuntimeException("Lỗi khi lấy thông tin sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO findByName(String name) {
        try {
            Product product = productRepository.findByName(name)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với tên: " + name));
            return productMapper.toDTO(product);
        } catch (Exception e) {
            log.error("Error finding product by name: {}", name, e);
            throw new RuntimeException("Lỗi khi tìm kiếm sản phẩm", e);
        }
    }

    @Override
    @Transactional
    public ProductDTO save(ProductDTO productDTO) {
        try {
            // Check if product with same name exists
            if (productRepository.existsByName(productDTO.getName())) {
                throw new RuntimeException("Sản phẩm với tên '" + productDTO.getName() + "' đã tồn tại");
            }

            // Get category
            Category category = categoryRepository.findById(productDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với ID: " + productDTO.getCategoryId()));

            Product product = productMapper.toEntity(productDTO, category);
            Product savedProduct = productRepository.save(product);
            return productMapper.toDTO(savedProduct);
        } catch (Exception e) {
            log.error("Error saving product", e);
            throw new RuntimeException("Lỗi khi lưu sản phẩm", e);
        }
    }

    @Override
    @Transactional
    public ProductDTO update(Long id, ProductDTO productDTO) {
        try {
            Product existingProduct = productRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với ID: " + id));

            // Check if name is changed and new name already exists
            if (!existingProduct.getName().equals(productDTO.getName())) {
                if (productRepository.existsByNameAndIdNot(productDTO.getName(), id)) {
                    throw new RuntimeException("Sản phẩm với tên '" + productDTO.getName() + "' đã tồn tại");
                }
            }

            // Get category
            Category category = categoryRepository.findById(productDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với ID: " + productDTO.getCategoryId()));

            productMapper.updateEntity(existingProduct, productDTO, category);
            Product updatedProduct = productRepository.save(existingProduct);
            return productMapper.toDTO(updatedProduct);
        } catch (Exception e) {
            log.error("Error updating product with id: {}", id, e);
            throw new RuntimeException("Lỗi khi cập nhật sản phẩm", e);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        try {
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với ID: " + id));

            productRepository.delete(product);
        } catch (Exception e) {
            log.error("Error deleting product with id: {}", id, e);
            throw new RuntimeException("Lỗi khi xóa sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findByActive(boolean active) {
        try {
            List<Product> products = productRepository.findByActive(active);
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding products by active status: {}", active, e);
            throw new RuntimeException("Lỗi khi lấy sản phẩm theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductDTO> findByActive(boolean active, Pageable pageable) {
        try {
            Page<Product> products = productRepository.findByActive(active, pageable);
            return products.map(productMapper::toDTO);
        } catch (Exception e) {
            log.error("Error finding products by active status with pagination: {}", active, e);
            throw new RuntimeException("Lỗi khi lấy sản phẩm theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findByCategoryId(Long categoryId) {
        try {
            List<Product> products = productRepository.findByCategoryId(categoryId);
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding products by category id: {}", categoryId, e);
            throw new RuntimeException("Lỗi khi lấy sản phẩm theo danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> searchByName(String keyword) {
        try {
            List<Product> products = productRepository.searchByName(keyword);
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error searching products by keyword: {}", keyword, e);
            throw new RuntimeException("Lỗi khi tìm kiếm sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductDTO> searchByNameAndActive(String keyword, boolean active, Pageable pageable) {
        try {
            Page<Product> products = productRepository.searchByNameAndActive(keyword, active, pageable);
            return products.map(productMapper::toDTO);
        } catch (Exception e) {
            log.error("Error searching products by keyword and active status: {}", keyword, e);
            throw new RuntimeException("Lỗi khi tìm kiếm sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        try {
            List<Product> products = productRepository.findByPriceRange(minPrice, maxPrice);
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding products by price range: {} - {}", minPrice, maxPrice, e);
            throw new RuntimeException("Lỗi khi lấy sản phẩm theo khoảng giá", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findByCategoryAndPriceRange(Long categoryId, BigDecimal minPrice, BigDecimal maxPrice) {
        try {
            List<Product> products = productRepository.findByCategoryAndPriceRange(categoryId, minPrice, maxPrice);
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding products by category and price range: {}", categoryId, e);
            throw new RuntimeException("Lỗi khi lấy sản phẩm theo danh mục và khoảng giá", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findLowStockProducts(Integer threshold) {
        try {
            List<Product> products = productRepository.findByQuantityLessThan(threshold);
            return products.stream()
                    .map(productMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding low stock products with threshold: {}", threshold, e);
            throw new RuntimeException("Lỗi khi lấy sản phẩm sắp hết hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countAllProducts() {
        try {
            return productRepository.count();
        } catch (Exception e) {
            log.error("Error counting products", e);
            throw new RuntimeException("Lỗi khi đếm số lượng sản phẩm", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countActiveProducts() {
        try {
            return productRepository.findByActive(true).size();
        } catch (Exception e) {
            log.error("Error counting active products", e);
            throw new RuntimeException("Lỗi khi đếm số lượng sản phẩm đang hoạt động", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countByCategoryId(Long categoryId) {
        try {
            return productRepository.findByCategoryId(categoryId).size();
        } catch (Exception e) {
            log.error("Error counting products by category id: {}", categoryId, e);
            throw new RuntimeException("Lỗi khi đếm số lượng sản phẩm theo danh mục", e);
        }
    }
}
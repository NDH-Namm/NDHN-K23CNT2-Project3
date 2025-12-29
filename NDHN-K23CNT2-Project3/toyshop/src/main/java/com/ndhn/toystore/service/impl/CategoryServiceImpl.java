package com.ndhn.toystore.service.impl;

import com.ndhn.toystore.model.dto.CategoryDTO;
import com.ndhn.toystore.model.entities.Category;
import com.ndhn.toystore.model.mapper.CategoryMapper;
import com.ndhn.toystore.repository.CategoryRepository;
import com.ndhn.toystore.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> findAll() {
        try {
            List<Category> categories = categoryRepository.findAll();
            return categories.stream()
                    .map(categoryMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all categories", e);
            throw new RuntimeException("Lỗi khi lấy danh sách danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDTO findById(Long id) {
        try {
            Category category = categoryRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với ID: " + id));
            return categoryMapper.toDTO(category);
        } catch (Exception e) {
            log.error("Error finding category by id: {}", id, e);
            throw new RuntimeException("Lỗi khi lấy thông tin danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDTO findByName(String name) {
        try {
            Category category = categoryRepository.findByName(name)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với tên: " + name));
            return categoryMapper.toDTO(category);
        } catch (Exception e) {
            log.error("Error finding category by name: {}", name, e);
            throw new RuntimeException("Lỗi khi tìm kiếm danh mục", e);
        }
    }

    @Override
    @Transactional
    public CategoryDTO save(CategoryDTO categoryDTO) {
        try {
            // Check if category with same name exists
            if (categoryRepository.existsByName(categoryDTO.getName())) {
                throw new RuntimeException("Danh mục với tên '" + categoryDTO.getName() + "' đã tồn tại");
            }

            Category category = categoryMapper.toEntity(categoryDTO);
            Category savedCategory = categoryRepository.save(category);
            return categoryMapper.toDTO(savedCategory);
        } catch (Exception e) {
            log.error("Error saving category", e);
            throw new RuntimeException("Lỗi khi lưu danh mục", e);
        }
    }

    @Override
    @Transactional
    public CategoryDTO update(Long id, CategoryDTO categoryDTO) {
        try {
            Category existingCategory = categoryRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với ID: " + id));

            // Check if name is changed and new name already exists
            if (!existingCategory.getName().equals(categoryDTO.getName())) {
                if (categoryRepository.existsByNameAndIdNot(categoryDTO.getName(), id)) {
                    throw new RuntimeException("Danh mục với tên '" + categoryDTO.getName() + "' đã tồn tại");
                }
            }

            categoryMapper.updateEntity(existingCategory, categoryDTO);
            Category updatedCategory = categoryRepository.save(existingCategory);
            return categoryMapper.toDTO(updatedCategory);
        } catch (Exception e) {
            log.error("Error updating category with id: {}", id, e);
            throw new RuntimeException("Lỗi khi cập nhật danh mục", e);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        try {
            Category category = categoryRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với ID: " + id));

            // Check if category has products
            if (!category.getProducts().isEmpty()) {
                throw new RuntimeException("Không thể xóa danh mục vì có sản phẩm đang thuộc danh mục này");
            }

            categoryRepository.delete(category);
        } catch (Exception e) {
            log.error("Error deleting category with id: {}", id, e);
            throw new RuntimeException("Lỗi khi xóa danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> findByStatus(boolean status) {
        try {
            List<Category> categories = categoryRepository.findByStatus(status);
            return categories.stream()
                    .map(categoryMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding categories by status: {}", status, e);
            throw new RuntimeException("Lỗi khi lấy danh mục theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> searchByName(String keyword) {
        try {
            List<Category> categories = categoryRepository.searchByName(keyword);
            return categories.stream()
                    .map(categoryMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error searching categories by keyword: {}", keyword, e);
            throw new RuntimeException("Lỗi khi tìm kiếm danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countAllCategories() {
        try {
            return categoryRepository.count();
        } catch (Exception e) {
            log.error("Error counting categories", e);
            throw new RuntimeException("Lỗi khi đếm số lượng danh mục", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatus(boolean status) {
        try {
            return categoryRepository.findByStatus(status).size();
        } catch (Exception e) {
            log.error("Error counting categories by status: {}", status, e);
            throw new RuntimeException("Lỗi khi đếm số lượng danh mục theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        try {
            return categoryRepository.existsByName(name);
        } catch (Exception e) {
            log.error("Error checking if category exists by name: {}", name, e);
            throw new RuntimeException("Lỗi khi kiểm tra tên danh mục", e);
        }
    }
}
package com.ndhn.toystore.service;

import com.ndhn.toystore.model.dto.CategoryDTO;
import java.util.List;

public interface CategoryService {

    // Basic CRUD operations
    List<CategoryDTO> findAll();
    CategoryDTO findById(Long id);
    CategoryDTO findByName(String name);
    CategoryDTO save(CategoryDTO categoryDTO);
    CategoryDTO update(Long id, CategoryDTO categoryDTO);
    void delete(Long id);

    // Additional operations
    List<CategoryDTO> findByStatus(boolean status);
    List<CategoryDTO> searchByName(String keyword);
    long countAllCategories();
    long countByStatus(boolean status);
    boolean existsByName(String name);
}
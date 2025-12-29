package com.ndhn.toystore.controller.admin;

import com.ndhn.toystore.model.dto.CategoryDTO;
import com.ndhn.toystore.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("pageTitle", "Quản lý danh mục");
        model.addAttribute("categories", categoryService.findAll());
        return "admin/category/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("pageTitle", "Thêm danh mục mới");
        model.addAttribute("categoryDTO", new CategoryDTO());
        return "admin/category/create";
    }

    @PostMapping("/create")
    public String createCategory(@Valid @ModelAttribute CategoryDTO categoryDTO,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        model.addAttribute("pageTitle", "Thêm danh mục mới");

        if (result.hasErrors()) {
            return "admin/category/create";
        }

        try {
            categoryService.save(categoryDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Danh mục đã được tạo thành công!");
            return "redirect:/admin/categories";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "admin/category/create";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("pageTitle", "Chỉnh sửa danh mục");

        try {
            CategoryDTO categoryDTO = categoryService.findById(id);
            model.addAttribute("categoryDTO", categoryDTO);
            return "admin/category/edit";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "redirect:/admin/categories";
        }
    }

    @PostMapping("/edit/{id}")
    public String updateCategory(@PathVariable Long id,
                                 @Valid @ModelAttribute CategoryDTO categoryDTO,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        model.addAttribute("pageTitle", "Chỉnh sửa danh mục");

        if (result.hasErrors()) {
            return "admin/category/edit";
        }

        try {
            categoryService.update(id, categoryDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Danh mục đã được cập nhật thành công!");
            return "redirect:/admin/categories";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "admin/category/edit";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        try {
            categoryService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Danh mục đã được xóa thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/categories";
    }
}
package com.ndhn.toystore.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleResourceNotFoundException(ResourceNotFoundException ex,
                                                  Model model,
                                                  RedirectAttributes redirectAttributes) {
        log.error("Resource not found: {}", ex.getMessage());

        if (ex.getMessage().contains("admin")) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("errorMessage", ex.getMessage());
        return "error/404";
    }

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(RuntimeException ex,
                                         Model model,
                                         RedirectAttributes redirectAttributes) {
        log.error("Runtime exception: {}", ex.getMessage());

        String currentUrl = getCurrentUrl();
        if (currentUrl != null && currentUrl.contains("/admin/")) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:" + currentUrl.substring(0, currentUrl.lastIndexOf("/"));
        }

        model.addAttribute("errorMessage", ex.getMessage());
        return "error/500";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex, Model model) {
        log.error("Unexpected error: {}", ex.getMessage(), ex);
        model.addAttribute("errorMessage", "Đã xảy ra lỗi không mong muốn. Vui lòng thử lại sau.");
        return "error/500";
    }

    private String getCurrentUrl() {
        // This is a simplified version. In real app, you'd get it from request
        return null;
    }
}
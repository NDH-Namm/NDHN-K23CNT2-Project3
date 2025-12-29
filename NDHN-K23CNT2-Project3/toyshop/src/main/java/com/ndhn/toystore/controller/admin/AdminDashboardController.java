package com.ndhn.toystore.controller.admin;

import com.ndhn.toystore.service.CategoryService;
import com.ndhn.toystore.service.CustomerService;
import com.ndhn.toystore.service.OrderService;
import com.ndhn.toystore.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final OrderService orderService;
    private final ProductService productService;
    private final CustomerService customerService;
    private final CategoryService categoryService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("pageTitle", "Dashboard");

        try {
            // Basic statistics
            long totalProducts = productService.countAllProducts();
            long activeProducts = productService.countActiveProducts();
            long totalCustomers = customerService.countAllCustomers();
            long totalOrders = orderService.countAllOrders();
            long pendingOrders = orderService.countByStatus("PENDING");
            long totalCategories = categoryService.countAllCategories();

            // Today's statistics
            LocalDate today = LocalDate.now();
            double todayRevenue = orderService.getRevenueByDate(today).doubleValue();
            long newOrdersToday = orderService.countOrdersByDate(today);

            // Prepare data for model
            model.addAttribute("totalProducts", totalProducts);
            model.addAttribute("activeProducts", activeProducts);
            model.addAttribute("totalCustomers", totalCustomers);
            model.addAttribute("totalOrders", totalOrders);
            model.addAttribute("pendingOrders", pendingOrders);
            model.addAttribute("totalCategories", totalCategories);
            model.addAttribute("todayRevenue", todayRevenue);
            model.addAttribute("newOrdersToday", newOrdersToday);

            // Recent orders
            model.addAttribute("recentOrders", orderService.getRecentOrders(10));

        } catch (Exception e) {
            model.addAttribute("error", "Lỗi khi tải dữ liệu dashboard: " + e.getMessage());
        }

        return "admin/dashboard";
    }
}
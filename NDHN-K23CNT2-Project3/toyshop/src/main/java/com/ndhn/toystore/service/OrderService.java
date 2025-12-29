package com.ndhn.toystore.service;

import com.ndhn.toystore.model.dto.OrderDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderService {

    // Basic CRUD operations
    List<OrderDTO> findAll();
    Page<OrderDTO> findAll(Pageable pageable);
    OrderDTO findById(Long id);
    OrderDTO findByOrderCode(String orderCode);
    OrderDTO save(OrderDTO orderDTO);
    OrderDTO update(Long id, OrderDTO orderDTO);
    void delete(Long id);

    // Additional operations
    List<OrderDTO> findByCustomerId(Long customerId);
    List<OrderDTO> findByStatus(String status);
    Page<OrderDTO> findByStatus(String status, Pageable pageable);
    List<OrderDTO> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    List<OrderDTO> findByCustomerIdAndStatus(Long customerId, String status);

    // Order management
    OrderDTO createOrder(OrderDTO orderDTO);
    OrderDTO updateOrderStatus(Long orderId, String status);
    OrderDTO cancelOrder(Long orderId, String reason);

    // Statistics
    long countAllOrders();
    long countByStatus(String status);
    long countOrdersByDate(LocalDate date);
    BigDecimal getRevenueByDate(LocalDate date);
    BigDecimal getTotalRevenue();
    BigDecimal getRevenueByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    // Recent orders
    List<OrderDTO> getRecentOrders(int limit);
    List<OrderDTO> getRecentOrdersByCustomer(Long customerId, int limit);
}
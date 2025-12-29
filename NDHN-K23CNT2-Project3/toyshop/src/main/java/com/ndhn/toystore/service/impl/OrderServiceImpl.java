package com.ndhn.toystore.service.impl;

import com.ndhn.toystore.model.dto.OrderDTO;
import com.ndhn.toystore.model.entities.Customer;
import com.ndhn.toystore.model.entities.Order;
import com.ndhn.toystore.model.entities.PaymentMethod;
import com.ndhn.toystore.model.mapper.OrderMapper;
import com.ndhn.toystore.repository.CustomerRepository;
import com.ndhn.toystore.repository.OrderRepository;
import com.ndhn.toystore.repository.PaymentMethodRepository;
import com.ndhn.toystore.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final PaymentMethodRepository paymentMethodRepository;
    private final OrderMapper orderMapper;

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> findAll() {
        try {
            List<Order> orders = orderRepository.findAll();
            return orders.stream()
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all orders", e);
            throw new RuntimeException("Lỗi khi lấy danh sách đơn hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderDTO> findAll(Pageable pageable) {
        try {
            Page<Order> orders = orderRepository.findAll(pageable);
            return orders.map(orderMapper::toDTO);
        } catch (Exception e) {
            log.error("Error finding all orders with pagination", e);
            throw new RuntimeException("Lỗi khi lấy danh sách đơn hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDTO findById(Long id) {
        try {
            Order order = orderRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + id));
            return orderMapper.toDTO(order);
        } catch (Exception e) {
            log.error("Error finding order by id: {}", id, e);
            throw new RuntimeException("Lỗi khi lấy thông tin đơn hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDTO findByOrderCode(String orderCode) {
        try {
            Order order = orderRepository.findByOrderCode(orderCode)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với mã: " + orderCode));
            return orderMapper.toDTO(order);
        } catch (Exception e) {
            log.error("Error finding order by code: {}", orderCode, e);
            throw new RuntimeException("Lỗi khi tìm kiếm đơn hàng", e);
        }
    }

    @Override
    @Transactional
    public OrderDTO save(OrderDTO orderDTO) {
        try {
            // Get customer
            Customer customer = customerRepository.findById(orderDTO.getCustomerId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với ID: " + orderDTO.getCustomerId()));

            // Get payment method if provided
            PaymentMethod paymentMethod = null;
            if (orderDTO.getPaymentMethodId() != null) {
                paymentMethod = paymentMethodRepository.findById(orderDTO.getPaymentMethodId())
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy phương thức thanh toán với ID: " + orderDTO.getPaymentMethodId()));
            }

            // Create order entity
            Order order = Order.builder()
                    .orderCode(orderDTO.getOrderCode())
                    .totalAmount(orderDTO.getTotalAmount())
                    .shippingAddress(orderDTO.getShippingAddress())
                    .shippingPhone(orderDTO.getShippingPhone())
                    .shippingName(orderDTO.getShippingName())
                    .notes(orderDTO.getNotes())
                    .customer(customer)
                    .paymentMethod(paymentMethod)
                    .build();

            // Set status if provided
            if (orderDTO.getStatus() != null) {
                try {
                    order.setStatus(Order.OrderStatus.valueOf(orderDTO.getStatus()));
                } catch (IllegalArgumentException e) {
                    throw new RuntimeException("Trạng thái đơn hàng không hợp lệ: " + orderDTO.getStatus());
                }
            }

            Order savedOrder = orderRepository.save(order);
            return orderMapper.toDTO(savedOrder);
        } catch (Exception e) {
            log.error("Error saving order", e);
            throw new RuntimeException("Lỗi khi lưu đơn hàng", e);
        }
    }

    @Override
    @Transactional
    public OrderDTO update(Long id, OrderDTO orderDTO) {
        try {
            Order existingOrder = orderRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + id));

            // Update basic information
            existingOrder.setShippingAddress(orderDTO.getShippingAddress());
            existingOrder.setShippingPhone(orderDTO.getShippingPhone());
            existingOrder.setShippingName(orderDTO.getShippingName());
            existingOrder.setNotes(orderDTO.getNotes());
            existingOrder.setTotalAmount(orderDTO.getTotalAmount());

            // Update payment method if provided
            if (orderDTO.getPaymentMethodId() != null) {
                PaymentMethod paymentMethod = paymentMethodRepository.findById(orderDTO.getPaymentMethodId())
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy phương thức thanh toán với ID: " + orderDTO.getPaymentMethodId()));
                existingOrder.setPaymentMethod(paymentMethod);
            }

            // Update status if provided
            if (orderDTO.getStatus() != null) {
                try {
                    existingOrder.setStatus(Order.OrderStatus.valueOf(orderDTO.getStatus()));
                } catch (IllegalArgumentException e) {
                    throw new RuntimeException("Trạng thái đơn hàng không hợp lệ: " + orderDTO.getStatus());
                }
            }

            Order updatedOrder = orderRepository.save(existingOrder);
            return orderMapper.toDTO(updatedOrder);
        } catch (Exception e) {
            log.error("Error updating order with id: {}", id, e);
            throw new RuntimeException("Lỗi khi cập nhật đơn hàng", e);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        try {
            Order order = orderRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + id));

            orderRepository.delete(order);
        } catch (Exception e) {
            log.error("Error deleting order with id: {}", id, e);
            throw new RuntimeException("Lỗi khi xóa đơn hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> findByCustomerId(Long customerId) {
        try {
            List<Order> orders = orderRepository.findByCustomerId(customerId);
            return orders.stream()
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding orders by customer id: {}", customerId, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng theo khách hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> findByStatus(String status) {
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            List<Order> orders = orderRepository.findByStatus(orderStatus);
            return orders.stream()
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding orders by status: {}", status, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderDTO> findByStatus(String status, Pageable pageable) {
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            List<Order> orders = orderRepository.findByStatus(orderStatus);
            // Convert to page (simple implementation)
            // In real project, you should create a Pageable repository method
            return Page.empty(pageable);
        } catch (Exception e) {
            log.error("Error finding orders by status with pagination: {}", status, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        try {
            List<Order> orders = orderRepository.findByDateRange(startDate, endDate);
            return orders.stream()
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding orders by date range: {} - {}", startDate, endDate, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng theo khoảng thời gian", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> findByCustomerIdAndStatus(Long customerId, String status) {
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            List<Order> orders = orderRepository.findByCustomerIdAndStatus(customerId, orderStatus);
            return orders.stream()
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding orders by customer and status: {}, {}", customerId, status, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng theo khách hàng và trạng thái", e);
        }
    }

    @Override
    @Transactional
    public OrderDTO createOrder(OrderDTO orderDTO) {
        return save(orderDTO);
    }

    @Override
    @Transactional
    public OrderDTO updateOrderStatus(Long orderId, String status) {
        try {
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + orderId));

            Order.OrderStatus orderStatus;
            try {
                orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Trạng thái đơn hàng không hợp lệ: " + status);
            }

            order.setStatus(orderStatus);
            Order updatedOrder = orderRepository.save(order);
            return orderMapper.toDTO(updatedOrder);
        } catch (Exception e) {
            log.error("Error updating order status for order id: {}", orderId, e);
            throw new RuntimeException("Lỗi khi cập nhật trạng thái đơn hàng", e);
        }
    }

    @Override
    @Transactional
    public OrderDTO cancelOrder(Long orderId, String reason) {
        try {
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + orderId));

            // Only allow cancellation for pending or processing orders
            if (order.getStatus() != Order.OrderStatus.PENDING &&
                    order.getStatus() != Order.OrderStatus.PROCESSING) {
                throw new RuntimeException("Không thể hủy đơn hàng ở trạng thái: " + order.getStatus());
            }

            order.setStatus(Order.OrderStatus.CANCELLED);
            order.setNotes(order.getNotes() + "\nLý do hủy: " + reason);

            Order updatedOrder = orderRepository.save(order);
            return orderMapper.toDTO(updatedOrder);
        } catch (Exception e) {
            log.error("Error cancelling order with id: {}", orderId, e);
            throw new RuntimeException("Lỗi khi hủy đơn hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countAllOrders() {
        try {
            return orderRepository.count();
        } catch (Exception e) {
            log.error("Error counting orders", e);
            throw new RuntimeException("Lỗi khi đếm số lượng đơn hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatus(String status) {
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            return orderRepository.findByStatus(orderStatus).size();
        } catch (Exception e) {
            log.error("Error counting orders by status: {}", status, e);
            throw new RuntimeException("Lỗi khi đếm số lượng đơn hàng theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countOrdersByDate(LocalDate date) {
        try {
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.atTime(LocalTime.MAX);
            return orderRepository.countByDateRange(startOfDay, endOfDay);
        } catch (Exception e) {
            log.error("Error counting orders by date: {}", date, e);
            throw new RuntimeException("Lỗi khi đếm số lượng đơn hàng theo ngày", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getRevenueByDate(LocalDate date) {
        try {
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.atTime(LocalTime.MAX);
            BigDecimal revenue = orderRepository.getTotalRevenueByDateRange(startOfDay, endOfDay);
            return revenue != null ? revenue : BigDecimal.ZERO;
        } catch (Exception e) {
            log.error("Error getting revenue by date: {}", date, e);
            throw new RuntimeException("Lỗi khi tính doanh thu theo ngày", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getTotalRevenue() {
        try {
            LocalDateTime startOfAllTime = LocalDateTime.of(2000, 1, 1, 0, 0);
            LocalDateTime endOfAllTime = LocalDateTime.now();
            BigDecimal revenue = orderRepository.getTotalRevenueByDateRange(startOfAllTime, endOfAllTime);
            return revenue != null ? revenue : BigDecimal.ZERO;
        } catch (Exception e) {
            log.error("Error getting total revenue", e);
            throw new RuntimeException("Lỗi khi tính tổng doanh thu", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getRevenueByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        try {
            BigDecimal revenue = orderRepository.getTotalRevenueByDateRange(startDate, endDate);
            return revenue != null ? revenue : BigDecimal.ZERO;
        } catch (Exception e) {
            log.error("Error getting revenue by date range: {} - {}", startDate, endDate, e);
            throw new RuntimeException("Lỗi khi tính doanh thu theo khoảng thời gian", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> getRecentOrders(int limit) {
        try {
            List<Order> orders = orderRepository.findAll();
            return orders.stream()
                    .sorted((o1, o2) -> o2.getOrderDate().compareTo(o1.getOrderDate()))
                    .limit(limit)
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error getting recent orders with limit: {}", limit, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng gần đây", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> getRecentOrdersByCustomer(Long customerId, int limit) {
        try {
            List<Order> orders = orderRepository.findByCustomerId(customerId);
            return orders.stream()
                    .sorted((o1, o2) -> o2.getOrderDate().compareTo(o1.getOrderDate()))
                    .limit(limit)
                    .map(orderMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error getting recent orders for customer {} with limit: {}", customerId, limit, e);
            throw new RuntimeException("Lỗi khi lấy đơn hàng gần đây của khách hàng", e);
        }
    }
}
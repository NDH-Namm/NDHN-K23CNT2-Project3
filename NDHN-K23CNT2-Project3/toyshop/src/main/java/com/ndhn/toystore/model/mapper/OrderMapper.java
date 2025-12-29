package com.ndhn.toystore.model.mapper;

import com.ndhn.toystore.model.dto.OrderDTO;
import com.ndhn.toystore.model.dto.OrderDetailDTO;
import com.ndhn.toystore.model.entities.Order;
import com.ndhn.toystore.model.entities.OrderDetail;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderDTO toDTO(Order order) {
        if (order == null) {
            return null;
        }

        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setOrderCode(order.getOrderCode());
        dto.setOrderDate(order.getOrderDate());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setShippingAddress(order.getShippingAddress());
        dto.setShippingPhone(order.getShippingPhone());
        dto.setShippingName(order.getShippingName());
        dto.setNotes(order.getNotes());
        dto.setStatus(order.getStatus().name());

        if (order.getCustomer() != null) {
            dto.setCustomerId(order.getCustomer().getId());
            dto.setCustomerName(order.getCustomer().getFullName());
        }

        if (order.getPaymentMethod() != null) {
            dto.setPaymentMethodId(order.getPaymentMethod().getId());
            dto.setPaymentMethodName(order.getPaymentMethod().getName());
        }

        if (order.getOrderDetails() != null && !order.getOrderDetails().isEmpty()) {
            dto.setOrderDetails(order.getOrderDetails().stream()
                    .map(this::toOrderDetailDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    private OrderDetailDTO toOrderDetailDTO(OrderDetail orderDetail) {
        OrderDetailDTO dto = new OrderDetailDTO();
        dto.setId(orderDetail.getId());
        dto.setQuantity(orderDetail.getQuantity());
        dto.setUnitPrice(orderDetail.getUnitPrice());
        dto.setSubTotal(orderDetail.getSubTotal());
        dto.setOrderId(orderDetail.getOrder().getId());
        dto.setProductId(orderDetail.getProduct().getId());
        dto.setProductName(orderDetail.getProduct().getName());
        dto.setProductImage(orderDetail.getProduct().getMainImage());

        return dto;
    }
}
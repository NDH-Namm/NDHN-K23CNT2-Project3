package com.ndhn.toystore.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {
    private Long id;
    private String orderCode;
    private LocalDateTime orderDate;

    @NotNull(message = "Tổng tiền không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Tổng tiền phải lớn hơn 0")
    private BigDecimal totalAmount;

    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    @Size(max = 500, message = "Địa chỉ không quá 500 ký tự")
    private String shippingAddress;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^[0-9]{10,11}$", message = "Số điện thoại không hợp lệ")
    private String shippingPhone;

    @NotBlank(message = "Tên người nhận không được để trống")
    @Size(max = 100, message = "Tên người nhận không quá 100 ký tự")
    private String shippingName;

    @Size(max = 1000, message = "Ghi chú không quá 1000 ký tự")
    private String notes;

    private String status;

    @NotNull(message = "Khách hàng không được để trống")
    private Long customerId;

    private Long paymentMethodId;
    private String customerName;
    private String paymentMethodName;

    private List<OrderDetailDTO> orderDetails;
}
package com.ndhn.toystore.model.mapper;

import com.ndhn.toystore.model.dto.CustomerDTO;
import com.ndhn.toystore.model.entities.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerDTO toDTO(Customer customer) {
        if (customer == null) {
            return null;
        }

        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setUsername(customer.getUsername());
        dto.setEmail(customer.getEmail());
        dto.setFullName(customer.getFullName());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setActive(customer.isActive());
        dto.setRole(customer.getRole().name());

        return dto;
    }

    public Customer toEntity(CustomerDTO dto) {
        if (dto == null) {
            return null;
        }

        return Customer.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .password(dto.getPassword()) // Password sẽ được mã hóa ở service
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .isActive(dto.isActive())
                .role(Customer.Role.valueOf(dto.getRole()))
                .build();
    }

    public void updateEntity(Customer customer, CustomerDTO dto) {
        if (dto == null || customer == null) {
            return;
        }

        customer.setEmail(dto.getEmail());
        customer.setFullName(dto.getFullName());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());
        customer.setActive(dto.isActive());

        if (dto.getRole() != null) {
            customer.setRole(Customer.Role.valueOf(dto.getRole()));
        }
    }
}
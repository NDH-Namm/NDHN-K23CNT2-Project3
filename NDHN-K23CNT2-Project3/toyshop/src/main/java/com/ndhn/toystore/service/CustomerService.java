package com.ndhn.toystore.service;

import com.ndhn.toystore.model.dto.CustomerDTO;
import java.util.List;

public interface CustomerService {

    // Basic CRUD operations
    List<CustomerDTO> findAll();
    CustomerDTO findById(Long id);
    CustomerDTO findByUsername(String username);
    CustomerDTO findByEmail(String email);
    CustomerDTO save(CustomerDTO customerDTO);
    CustomerDTO update(Long id, CustomerDTO customerDTO);
    void delete(Long id);

    // Additional operations
    List<CustomerDTO> findByRole(String role);
    List<CustomerDTO> findByActive(boolean active);
    List<CustomerDTO> search(String keyword);

    // Authentication
    CustomerDTO register(CustomerDTO customerDTO);
    CustomerDTO login(String username, String password);
    void changePassword(Long customerId, String oldPassword, String newPassword);

    // Statistics
    long countAllCustomers();
    long countByRole(String role);
    long countByActive(boolean active);

    // Validation
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
package com.ndhn.toystore.service.impl;

import com.ndhn.toystore.model.dto.CustomerDTO;
import com.ndhn.toystore.model.entities.Customer;
import com.ndhn.toystore.model.mapper.CustomerMapper;
import com.ndhn.toystore.repository.CustomerRepository;
import com.ndhn.toystore.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDTO> findAll() {
        try {
            List<Customer> customers = customerRepository.findAll();
            return customers.stream()
                    .map(customerMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all customers", e);
            throw new RuntimeException("Lỗi khi lấy danh sách khách hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDTO findById(Long id) {
        try {
            Customer customer = customerRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với ID: " + id));
            return customerMapper.toDTO(customer);
        } catch (Exception e) {
            log.error("Error finding customer by id: {}", id, e);
            throw new RuntimeException("Lỗi khi lấy thông tin khách hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDTO findByUsername(String username) {
        try {
            Customer customer = customerRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với tên đăng nhập: " + username));
            return customerMapper.toDTO(customer);
        } catch (Exception e) {
            log.error("Error finding customer by username: {}", username, e);
            throw new RuntimeException("Lỗi khi tìm kiếm khách hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDTO findByEmail(String email) {
        try {
            Customer customer = customerRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với email: " + email));
            return customerMapper.toDTO(customer);
        } catch (Exception e) {
            log.error("Error finding customer by email: {}", email, e);
            throw new RuntimeException("Lỗi khi tìm kiếm khách hàng", e);
        }
    }

    @Override
    @Transactional
    public CustomerDTO save(CustomerDTO customerDTO) {
        try {
            // Check if username already exists
            if (customerRepository.existsByUsername(customerDTO.getUsername())) {
                throw new RuntimeException("Tên đăng nhập '" + customerDTO.getUsername() + "' đã tồn tại");
            }

            // Check if email already exists
            if (customerRepository.existsByEmail(customerDTO.getEmail())) {
                throw new RuntimeException("Email '" + customerDTO.getEmail() + "' đã được sử dụng");
            }

            // Encode password
            customerDTO.setPassword(passwordEncoder.encode(customerDTO.getPassword()));

            Customer customer = customerMapper.toEntity(customerDTO);
            Customer savedCustomer = customerRepository.save(customer);
            return customerMapper.toDTO(savedCustomer);
        } catch (Exception e) {
            log.error("Error saving customer", e);
            throw new RuntimeException("Lỗi khi lưu thông tin khách hàng", e);
        }
    }

    @Override
    @Transactional
    public CustomerDTO update(Long id, CustomerDTO customerDTO) {
        try {
            Customer existingCustomer = customerRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với ID: " + id));

            // Check if username is changed and new username already exists
            if (!existingCustomer.getUsername().equals(customerDTO.getUsername())) {
                if (customerRepository.existsByUsernameAndIdNot(customerDTO.getUsername(), id)) {
                    throw new RuntimeException("Tên đăng nhập '" + customerDTO.getUsername() + "' đã tồn tại");
                }
            }

            // Check if email is changed and new email already exists
            if (!existingCustomer.getEmail().equals(customerDTO.getEmail())) {
                if (customerRepository.existsByEmailAndIdNot(customerDTO.getEmail(), id)) {
                    throw new RuntimeException("Email '" + customerDTO.getEmail() + "' đã được sử dụng");
                }
            }

            // Keep original password if not changed
            if (customerDTO.getPassword() == null || customerDTO.getPassword().isEmpty()) {
                customerDTO.setPassword(existingCustomer.getPassword());
            } else {
                customerDTO.setPassword(passwordEncoder.encode(customerDTO.getPassword()));
            }

            customerMapper.updateEntity(existingCustomer, customerDTO);
            existingCustomer.setUsername(customerDTO.getUsername());
            existingCustomer.setEmail(customerDTO.getEmail());
            existingCustomer.setPassword(customerDTO.getPassword());

            Customer updatedCustomer = customerRepository.save(existingCustomer);
            return customerMapper.toDTO(updatedCustomer);
        } catch (Exception e) {
            log.error("Error updating customer with id: {}", id, e);
            throw new RuntimeException("Lỗi khi cập nhật thông tin khách hàng", e);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        try {
            Customer customer = customerRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với ID: " + id));

            customerRepository.delete(customer);
        } catch (Exception e) {
            log.error("Error deleting customer with id: {}", id, e);
            throw new RuntimeException("Lỗi khi xóa khách hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDTO> findByRole(String role) {
        try {
            Customer.Role customerRole = Customer.Role.valueOf(role.toUpperCase());
            List<Customer> customers = customerRepository.findByRole(customerRole);
            return customers.stream()
                    .map(customerMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding customers by role: {}", role, e);
            throw new RuntimeException("Lỗi khi lấy khách hàng theo vai trò", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDTO> findByActive(boolean active) {
        try {
            List<Customer> customers = customerRepository.findByIsActive(active);
            return customers.stream()
                    .map(customerMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding customers by active status: {}", active, e);
            throw new RuntimeException("Lỗi khi lấy khách hàng theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDTO> search(String keyword) {
        try {
            List<Customer> customers = customerRepository.search(keyword);
            return customers.stream()
                    .map(customerMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error searching customers by keyword: {}", keyword, e);
            throw new RuntimeException("Lỗi khi tìm kiếm khách hàng", e);
        }
    }

    @Override
    @Transactional
    public CustomerDTO register(CustomerDTO customerDTO) {
        try {
            // Default role for registration is USER
            customerDTO.setRole("USER");
            return save(customerDTO);
        } catch (Exception e) {
            log.error("Error registering customer", e);
            throw new RuntimeException("Lỗi khi đăng ký tài khoản", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDTO login(String username, String password) {
        try {
            Customer customer = customerRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("Tên đăng nhập hoặc mật khẩu không đúng"));

            // Verify password
            if (!passwordEncoder.matches(password, customer.getPassword())) {
                throw new RuntimeException("Tên đăng nhập hoặc mật khẩu không đúng");
            }

            // Check if account is active
            if (!customer.isActive()) {
                throw new RuntimeException("Tài khoản đã bị khóa");
            }

            return customerMapper.toDTO(customer);
        } catch (Exception e) {
            log.error("Error logging in customer: {}", username, e);
            throw new RuntimeException("Lỗi khi đăng nhập", e);
        }
    }

    @Override
    @Transactional
    public void changePassword(Long customerId, String oldPassword, String newPassword) {
        try {
            Customer customer = customerRepository.findById(customerId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng"));

            // Verify old password
            if (!passwordEncoder.matches(oldPassword, customer.getPassword())) {
                throw new RuntimeException("Mật khẩu cũ không đúng");
            }

            // Set new password
            customer.setPassword(passwordEncoder.encode(newPassword));
            customerRepository.save(customer);
        } catch (Exception e) {
            log.error("Error changing password for customer id: {}", customerId, e);
            throw new RuntimeException("Lỗi khi đổi mật khẩu", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countAllCustomers() {
        try {
            return customerRepository.count();
        } catch (Exception e) {
            log.error("Error counting customers", e);
            throw new RuntimeException("Lỗi khi đếm số lượng khách hàng", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countByRole(String role) {
        try {
            Customer.Role customerRole = Customer.Role.valueOf(role.toUpperCase());
            return customerRepository.findByRole(customerRole).size();
        } catch (Exception e) {
            log.error("Error counting customers by role: {}", role, e);
            throw new RuntimeException("Lỗi khi đếm số lượng khách hàng theo vai trò", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long countByActive(boolean active) {
        try {
            return customerRepository.findByIsActive(active).size();
        } catch (Exception e) {
            log.error("Error counting customers by active status: {}", active, e);
            throw new RuntimeException("Lỗi khi đếm số lượng khách hàng theo trạng thái", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {
        try {
            return customerRepository.existsByUsername(username);
        } catch (Exception e) {
            log.error("Error checking if customer exists by username: {}", username, e);
            throw new RuntimeException("Lỗi khi kiểm tra tên đăng nhập", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        try {
            return customerRepository.existsByEmail(email);
        } catch (Exception e) {
            log.error("Error checking if customer exists by email: {}", email, e);
            throw new RuntimeException("Lỗi khi kiểm tra email", e);
        }
    }
}
package com.ndhn.toystore.repository;

import com.ndhn.toystore.model.entities.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {

    Optional<PaymentMethod> findByName(String name);

    List<PaymentMethod> findByEnabled(boolean enabled);

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}
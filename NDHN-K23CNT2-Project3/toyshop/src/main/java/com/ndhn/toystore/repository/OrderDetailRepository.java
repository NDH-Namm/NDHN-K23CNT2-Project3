package com.ndhn.toystore.repository;

import com.ndhn.toystore.model.entities.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    List<OrderDetail> findByOrderId(Long orderId);

    @Query("SELECT od FROM OrderDetail od WHERE od.product.id = :productId")
    List<OrderDetail> findByProductId(@Param("productId") Long productId);

    @Query("SELECT SUM(od.quantity) FROM OrderDetail od WHERE od.product.id = :productId")
    Long getTotalSoldQuantityByProductId(@Param("productId") Long productId);

    @Query("SELECT od.product.id, SUM(od.quantity) as totalSold FROM OrderDetail od GROUP BY od.product.id ORDER BY totalSold DESC")
    List<Object[]> findTopSellingProducts();
}
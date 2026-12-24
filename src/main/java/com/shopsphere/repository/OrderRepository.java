package com.shopsphere.repository;

import com.shopsphere.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.shopsphere.entity.OrderStatus;
import java.math.BigDecimal;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<Order> findByReference(String reference);
    Optional<Order> findByReferenceAndUserId(String reference, Long userId);
    List<Order> findTop5ByOrderByCreatedAtDesc();
    List<Order> findByStatusOrderByCreatedAtDesc(OrderStatus status);
    long countByStatus(OrderStatus status);

    @Query("select coalesce(sum(o.total), 0) from Order o where o.status = :status")
    BigDecimal sumTotalByStatus(@Param("status") OrderStatus status);

    /** Each row: year, month, delivered sales. */
    @Query("""
        select year(o.createdAt), month(o.createdAt), sum(o.total) from Order o
        where o.status = :status
        group by year(o.createdAt), month(o.createdAt)
        order by year(o.createdAt), month(o.createdAt)
        """)
    List<Object[]> monthlySales(@Param("status") OrderStatus status);
}

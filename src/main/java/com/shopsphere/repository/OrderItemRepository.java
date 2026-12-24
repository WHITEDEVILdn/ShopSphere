package com.shopsphere.repository;

import com.shopsphere.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import com.shopsphere.entity.OrderStatus;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    /** Each row: product id, units sold (cancelled orders excluded). */
    @Query("""
        select i.product.id, sum(i.quantity) from OrderItem i
        where i.order.status <> com.shopsphere.entity.OrderStatus.CANCELLED
        group by i.product.id order by sum(i.quantity) desc
        """)
    List<Object[]> bestSellers(Pageable pageable);
    boolean existsByOrderUserIdAndProductIdAndOrderStatus(Long userId, Long productId, OrderStatus status);
    List<OrderItem> findByOrderUserId(Long userId);
}

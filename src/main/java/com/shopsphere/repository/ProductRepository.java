package com.shopsphere.repository;

import com.shopsphere.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("""
        select p from Product p
        where p.active = true and p.category.active = true
          and lower(p.name) like lower(concat('%', :search, '%'))
          and (:categoryId is null or p.category.id = :categoryId)
          and (:minPrice is null or p.price >= :minPrice)
          and (:maxPrice is null or p.price <= :maxPrice)
        """)
    Page<Product> search(@Param("search") String search, @Param("categoryId") Long categoryId,
                         @Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice,
                         Pageable pageable);
    List<Product> findByFeaturedTrueAndActiveTrue();
    List<Product> findByActiveTrueAndStockGreaterThan(int stock);
    List<Product> findByActiveTrueAndStockLessThanEqual(int stock);
}

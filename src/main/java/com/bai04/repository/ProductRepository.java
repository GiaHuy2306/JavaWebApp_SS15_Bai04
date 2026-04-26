package com.bai04.repository;

import com.bai04.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByCategoryAndStatus(String category, String status);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p 
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :category 
        AND p.status = 'ACTIVE'
    """)
    int applyDiscount(
            @Param("category") String category,
            @Param("discount") double discount
    );
}

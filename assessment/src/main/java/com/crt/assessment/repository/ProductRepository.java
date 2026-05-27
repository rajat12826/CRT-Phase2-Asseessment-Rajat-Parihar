package com.crt.assessment.repository;

import com.crt.assessment.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Q7
    @Query("SELECT p FROM Product p WHERE p.price < :price AND p.category = :category")
    List<Product> findCheapProducts(@Param("price") double price, @Param("category") String category);
}

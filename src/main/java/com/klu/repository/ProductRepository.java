package com.klu.repository;

import com.klu.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Basic find
    List<Product> findByCategory(String category);

    Product findByName(String name);

    // AND condition
    List<Product> findByCategoryAndPriceGreaterThan(String category, double price);

    // OR condition
    List<Product> findByCategoryOrName(String category, String name);

    // BETWEEN
    List<Product> findByPriceBetween(double min, double max);

    // LIKE
    List<Product> findByNameLike(String pattern);

    // GREATER THAN
    List<Product> findByPriceGreaterThan(double price);

    // COUNT
    long countByCategory(String category);

    // EXISTS
    boolean existsByName(String name);

    // DELETE
    @Transactional
    void deleteByName(String name);

    // JPQL (custom query)
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();
}
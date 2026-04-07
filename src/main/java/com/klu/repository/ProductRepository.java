package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.klu.model.Product;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {

    List findByCategory(String category);

    List findByPriceBetween(double min, double max);

    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List findAllSortedByPrice();

    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List findExpensiveProducts(double price);

    @Query("SELECT p FROM Product p WHERE p.category = ?1")
    List findProductsByCategory(String category);
}
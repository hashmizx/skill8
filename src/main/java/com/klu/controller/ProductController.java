package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // ✅ Test API
    @GetMapping("/test")
    public String test() {
        return "Product API Working";
    }

    // ✅ Add Product
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product saved = repo.save(product);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get All Products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(repo.findAll());
    }

    // ✅ Get Products by Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(repo.findByCategory(category));
    }

    // ✅ Filter by Price Range
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByPrice(
            @RequestParam double min,
            @RequestParam double max) {

        return ResponseEntity.ok(repo.findByPriceBetween(min, max));
    }

    // ✅ Sort by Price
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> sortedProducts() {
        return ResponseEntity.ok(repo.findAllSortedByPrice());
    }

    // ✅ Expensive Products
    @GetMapping("/expensive/{price}")
    public ResponseEntity<List<Product>> expensiveProducts(@PathVariable double price) {
        return ResponseEntity.ok(repo.findExpensiveProducts(price));
    }
}
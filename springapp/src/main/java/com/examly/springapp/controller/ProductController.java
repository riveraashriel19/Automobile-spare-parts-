package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Product> add(@RequestBody Product p) {
        return new ResponseEntity<>(service.addProduct(p), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProductById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product p) {
        return ResponseEntity.ok(service.updateProduct(id, p));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        List<Product> list = service.getProductByName(name);
        if (list.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found with name: " + name);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getByCategoryName(@PathVariable String categoryName) {
        return ResponseEntity.ok(service.getProductsByCategoryName(categoryName));
    }
}

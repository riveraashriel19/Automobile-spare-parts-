package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo repo;

    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product product) {
        Product p = getProductById(id);
        p.setProductName(product.getProductName());
        p.setDescription(product.getDescription());
        p.setCategory(product.getCategory());
        return repo.save(p);
    }

    public List<Product> getProductByName(String name) {
        return repo.findByProductName(name);
    }

    public List<Product> getProductsByCategoryName(String categoryName) {
        return repo.findByCategoryCategoryName(categoryName);
    }
}

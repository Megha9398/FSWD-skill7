package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Product;
import com.klu.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    ProductRepo pr;

    // CREATE
    public Product addProduct(Product product) {
        return pr.save(product);
    }

    // READ ALL
    public List<Product> getAllProducts() {
        return pr.findAll();
    }

    // READ BY ID
    public Product getProductById(Long id) {
        return pr.findById(id)
                 .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    // UPDATE
    public Product updateProduct(Long id, Product product) {
        Product existing = pr.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (product.getName() != null) {
            existing.setName(product.getName());
        }

        if (product.getPrice() != null) {
            existing.setPrice(product.getPrice());
        }

        if (product.getQuantity() != null) {
            existing.setQuantity(product.getQuantity());
        }

        if (product.getImageUrl() != null) {
            existing.setImageUrl(product.getImageUrl());
        }

        return pr.save(existing);
    }

    // DELETE
    public void deleteProduct(Long id) {
        if (!pr.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        pr.deleteById(id);
    }
}
package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>(List.of(
            new Product(1L, "Bàn phím cơ", 1200000),
            new Product(2L, "Chuột không dây", 450000),
            new Product(3L, "Màn hình 24 inch", 3200000)
    ));

    public List<Product> getAllProducts() {
        return products;
    }

    public Product addProduct(Product product) {
        if (product.getId() == null) {
            long nextId = products.stream()
                    .mapToLong(p -> p.getId() != null ? p.getId() : 0L)
                    .max()
                    .orElse(0L) + 1L;
            product.setId(nextId);
        }
        products.add(product);
        return product;
    }

    public Optional<Product> updateProduct(Long id, Product updatedProduct) {
        for (Product p : products) {
            if (p.getId() != null && p.getId().equals(id)) {
                p.setName(updatedProduct.getName());
                p.setPrice(updatedProduct.getPrice());
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    public boolean deleteProduct(Long id) {
        return products.removeIf(p -> p.getId() != null && p.getId().equals(id));
    }
}
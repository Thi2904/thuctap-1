package com.thuctap.product.service;

import com.thuctap.product.entity.Product;
import com.thuctap.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Product save(Product p) {
        return productRepository.save(p);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    public void deleteProduct(Long id) {

    }
}

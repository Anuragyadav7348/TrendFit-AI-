package com.trendfit.service;

import com.trendfit.entity.Product;
import com.trendfit.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add Product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product By ID
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // Delete Product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Smart Clothing Recommendation
    public List<Product> recommendProducts(
            String category,
            String color,
            String size,
            double maxBudget) {

        return productRepository.findAll()
                .stream()
                .filter(product ->
                        category == null ||
                                category.isBlank() ||
                                (product.getCategory() != null &&
                                        product.getCategory().equalsIgnoreCase(category)))
                .filter(product ->
                        color == null ||
                                color.isBlank() ||
                                (product.getColor() != null &&
                                        product.getColor().equalsIgnoreCase(color)))
                .filter(product ->
                        size == null ||
                                size.isBlank() ||
                                (product.getSize() != null &&
                                        product.getSize().equalsIgnoreCase(size)))
                .filter(product -> product.getPrice() <= maxBudget)
                .toList();
    }
}
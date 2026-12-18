package com.vinyaayurveda.backend.controller;

import com.vinyaayurveda.backend.model.Product;
import com.vinyaayurveda.backend.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductRepository productRepository;
    private static final String ADMIN_TOKEN = "VINYA-ADMIN-2026";

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private void requireAdmin(String token) {
        if (token == null || !ADMIN_TOKEN.equals(token.trim())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Admin authentication required");
        }
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @PostMapping
    public Product addProduct(
            @RequestHeader(value = "X-Admin-Token", required = false) String token,
            @RequestBody Product product
    ) {
        requireAdmin(token);
        product.setProductId(0);
        return productRepository.save(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @RequestHeader(value = "X-Admin-Token", required = false) String token,
            @PathVariable int id,
            @RequestBody Product input
    ) {
        requireAdmin(token);
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        existing.setProductName(input.getProductName());
        existing.setProductType(input.getProductType());
        existing.setPrice(input.getPrice());
        existing.setDescription(input.getDescription());
        return productRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(
            @RequestHeader(value = "X-Admin-Token", required = false) String token,
            @PathVariable int id
    ) {
        requireAdmin(token);
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        productRepository.deleteById(id);
    }
}
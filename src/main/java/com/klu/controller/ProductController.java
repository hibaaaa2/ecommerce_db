package com.klu.controller;

import com.klu.model.Product;
import com.klu.exception.ProductNotFoundException;
import com.klu.service.ProductService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    // Constructor Injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // ✅ CREATE Product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    // ✅ READ All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // ✅ READ Product By ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);

        if (product == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }

        return product;
    }

    // ✅ UPDATE Product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {

        Product updatedProduct = productService.updateProduct(id, product);

        if (updatedProduct == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }

        return updatedProduct;
    }

    // ❌ REMOVE THIS (useless for project / viva risk)
    // @GetMapping("/test-generic")
    // public int testGeneric() {
    //     return 10/0;
    // }

    // ✅ DELETE Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {

        Product product = productService.getProductById(id);

        if (product == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }

        productService.deleteProduct(id);

        return "Product deleted successfully";
    }
}
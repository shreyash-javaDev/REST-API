package com.jlw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jlw.entity.Product;
import com.jlw.service.ProductService;



@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }
    @GetMapping("/test")
    public String test() {
        return "Working";
    }
    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Long id,
                               @RequestBody Product product) {

        Product existingProduct = productService.getProductById(id);

        if (existingProduct != null) {

            if (product.getName() != null) {
                existingProduct.setName(product.getName());
            }

            if (product.getPrice() != null) {
                existingProduct.setPrice(product.getPrice());
            }

            if (product.getQuantity() != null) {
                existingProduct.setQuantity(product.getQuantity());
            }

            return productService.addProduct(existingProduct);
        }

        return null;
    }
}

package com.example.session8.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.session8.model.response.Product;
import com.example.session8.service.ProductService;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestParam("name") String name, @RequestParam("price") Double price,
            @RequestParam("image") MultipartFile image) throws Exception {

        Product newProduct = productService.createProduct(name, price, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

}

package com.example.session8.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.session8.model.response.Product;

@Service
public class ProductService {
    private final List<Product> db = new ArrayList<>();
    private Long idCounter = 1L;

    private final FileService fileService;

    public ProductService(FileService fileService) {
        this.fileService = fileService;
    }

    public Product createProduct(String name, Double price, MultipartFile image) throws Exception {
        String savedImageName = fileService.saveFileWithUUID(image);

        Product product = new Product(idCounter++, name, price, savedImageName);
        db.add(product);

        return product;
    }
}

package com.ra.service;

import com.ra.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    private final List<Product> products =  new ArrayList<>();
    private final String UPLOAD_DIR = "uploads/";

    public Product createProduct(String name, Double price, MultipartFile file) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if(price == null || price <= 0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        if(file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Product image cannot be empty");
        }
        try{
            String originalName = file.getOriginalFilename();
            String extension = originalName.substring(originalName.lastIndexOf("."));

            String newFileName = "image_" +  UUID.randomUUID() + extension;

            File folder = new File(UPLOAD_DIR);
            if (!folder.exists()) {
                folder.mkdir();
            }

            // Lưu file
            Path path =  Paths.get(UPLOAD_DIR + newFileName);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            Product product = new Product((long) (products.size()+1), name, price,newFileName);
            products.add(product);
            return product;

        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi lưu file ảnh");
        }
    }
    public List<Product> getAllProducts() {
        return products;
    }
}

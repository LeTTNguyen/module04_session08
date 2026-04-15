package com.ra.controller;

import com.ra.model.Product;
import com.ra.service.ProductService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(@RequestParam String name, @RequestParam Double price, @RequestParam("image") MultipartFile image) {
        Product product = productService.createProduct(name, price, image);
        return ResponseEntity.ok().body(product);
    }
}

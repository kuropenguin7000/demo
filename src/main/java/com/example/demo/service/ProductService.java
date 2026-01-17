package com.example.demo.service;

import com.example.demo.dto.ProductDto;

public interface ProductService {
    ProductDto createProduct(ProductDto productDto);
    ProductDto updateProduct(ProductDto productDto);
    ProductDto getProduct(Long id);
    void deleteProduct(Long id);
}

package com.example.demo.service;

import com.example.demo.dto.ProductDto;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final static String PRODUCT_KEY = "product";

    private final ProductRepository productRepository;

    @CachePut(value = PRODUCT_KEY, key = "#result.id()")
    @Override
    public ProductDto createProduct(ProductDto productDto) {
        Product product = productRepository.save(Product.builder()
            .name(productDto.name())
            .price(productDto.price())
            .build());

        return new ProductDto(product.getId(), product.getName(), product.getPrice());
    }

    @CachePut(value = PRODUCT_KEY, key = "#result.id()")
    @Override
    public ProductDto updateProduct(ProductDto productDto) {
        Product product = productRepository.findById(productDto.id())
            .orElseThrow(() -> new IllegalArgumentException(
                "product not found with id: " + productDto.id()));

        product.setName(productDto.name());
        product.setPrice(productDto.price());

        Product updatedProduct = productRepository.save(product);

        return new ProductDto(updatedProduct.getId(),
            updatedProduct.getName(),
            updatedProduct.getPrice());
    }

    @Cacheable(value = PRODUCT_KEY, key = "#id")
    @Override
    public ProductDto getProduct(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "product not found with id: " + id));

        return new ProductDto(product.getId(), product.getName(), product.getPrice());
    }

    @CacheEvict(value = PRODUCT_KEY, key = "#id")
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}

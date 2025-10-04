package com.sprk.product_management.service;

import com.sprk.product_management.dto.PagedResponseDto;
import com.sprk.product_management.dto.ProductDto;
import com.sprk.product_management.entity.Product;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ProductService {
    ProductDto saveProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Long id);

    ProductDto updateProductById(Long id, @Valid ProductDto productDto);

    boolean deleteProductById(Long id);

    PagedResponseDto<ProductDto> getProducts(int page, int size, String sortBy, String direction);
}

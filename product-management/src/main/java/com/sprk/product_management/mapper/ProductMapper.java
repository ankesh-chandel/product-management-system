package com.sprk.product_management.mapper;

import com.sprk.product_management.dto.ProductDto;
import com.sprk.product_management.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product mappedProductDtoToProduct(ProductDto productDto){
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        return product;
    }

    public ProductDto mappedProductToProductDto(Product product){
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setStockQuantity(product.getStockQuantity());
        productDto.setCreatedBy(product.getCreatedBy());
        productDto.setCreatedAt(product.getCreatedAt());
        productDto.setUpdatedBy(product.getUpdatedBy());
        productDto.setUpdatedAt(product.getUpdatedAt());
        return productDto;
    }
}

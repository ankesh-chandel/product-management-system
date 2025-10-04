package com.sprk.product_management.service.impl;

import com.sprk.product_management.dto.PagedResponseDto;
import com.sprk.product_management.dto.ProductDto;
import com.sprk.product_management.entity.Product;
import com.sprk.product_management.mapper.ProductMapper;
import com.sprk.product_management.repository.ProductRepository;
import com.sprk.product_management.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    @Override
    public ProductDto saveProduct(ProductDto productDto) {
        Product product = productMapper.mappedProductDtoToProduct(productDto);
        Product savedProduct = productRepository.save(product);

        ProductDto savedProductDto = productMapper.mappedProductToProductDto(savedProduct);
        return savedProductDto;
    }


    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepository.findAll();

        return products.stream()
                .map(productMapper::mappedProductToProductDto)
                .collect(Collectors.toList());
    }

    @Override
    public PagedResponseDto<ProductDto> getProducts(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.findAll(pageable);

        List<ProductDto> productDtos = productPage.getContent()
                .stream()
                .map(productMapper::mappedProductToProductDto)
                .collect(Collectors.toList());

        return new PagedResponseDto<>(
                productDtos,
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast()
        );
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        ProductDto productDto = productMapper.mappedProductToProductDto(product);

        return productDto;
    }

    @Override
    public boolean deleteProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null){
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public ProductDto updateProductById(Long id, ProductDto productDto) {
        Product product = productRepository.findById(id).orElse(null);

        if(product != null){
            if(productDto.getName() != null){
                product.setName(productDto.getName());
            }

            if(productDto.getDescription() != null){
                product.setDescription(productDto.getDescription());
            }

            if(productDto.getPrice()!=null){
                product.setPrice(productDto.getPrice());
            }

            if(productDto.getStockQuantity()!=null){
                product.setStockQuantity(productDto.getStockQuantity());
            }

            Product updatedProduct = productRepository.save(product);
            ProductDto updatedProductDto = productMapper.mappedProductToProductDto(updatedProduct);
            return updatedProductDto;
        }

        return null;
    }


}

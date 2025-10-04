package com.sprk.product_management.controller;

import com.sprk.product_management.dto.PagedResponseDto;
import com.sprk.product_management.dto.ProductDto;
import com.sprk.product_management.entity.Product;
import com.sprk.product_management.repository.ProductRepository;
import com.sprk.product_management.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Validated
public class ProductController {

    private final ProductService productService;

    @PostMapping("/product")
    public ProductDto addProduct(@Valid @RequestBody ProductDto productDto) {
        ProductDto savedProductDto = productService.saveProduct(productDto);
        return savedProductDto;
    }

    @GetMapping("/product")
    public List<ProductDto> getProducts() {
        List<ProductDto> productDtos = productService.getAllProducts();
        return productDtos;
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        ProductDto existingProduct = productService.getProductById(id);
        if (existingProduct != null) {
            return ResponseEntity.ok(existingProduct);
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(String.format("Product with id " + id + " not found"));

    }

    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable Long id){
        if (productService.deleteProductById(id)){
            return String.format("Product with id "+id+" deleted successfully");
        }
        return String.format("Product with id "+id+" not found");
    }


    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDto productDto) {
        ProductDto updatedProduct = productService.updateProductById(id, productDto);

        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(String.format("Product with id " + id + " not found"));
    }

    @GetMapping("/paginated/products")
    public ResponseEntity<PagedResponseDto<ProductDto>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        PagedResponseDto<ProductDto> response = productService.getProducts(page, size, sortBy, direction);
        return ResponseEntity.ok(response);
    }
}

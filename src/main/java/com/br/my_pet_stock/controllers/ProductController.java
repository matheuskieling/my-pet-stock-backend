package com.br.my_pet_stock.controllers;

import com.br.my_pet_stock.business.ProductService;
import com.br.my_pet_stock.domain.DTO.request.ProductRequestDto;
import com.br.my_pet_stock.domain.DTO.response.ApiResponse;
import com.br.my_pet_stock.domain.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable UUID id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success(product, new ArrayList<>()));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(ApiResponse.success(products, new ArrayList<>()));
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody ProductRequestDto productRequest) {
        Product product = productService.createProduct(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(product, new ArrayList<>()));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<Product>> updateProduct(@RequestParam UUID id, @RequestBody ProductRequestDto productRequest) {
        Product updatedProduct = productService.updateProduct(id, productRequest);
        if (updatedProduct == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ApiResponse.success(updatedProduct, new ArrayList<>()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id) {
        Boolean found = productService.deleteProduct(id);
        if (!found) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

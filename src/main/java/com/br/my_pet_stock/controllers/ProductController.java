package com.br.my_pet_stock.controllers;

import com.br.my_pet_stock.business.ProductService;
import com.br.my_pet_stock.domain.DTO.request.ProductRequestDto;
import com.br.my_pet_stock.domain.DTO.response.ApiResponse;
import com.br.my_pet_stock.domain.entities.Product;
import com.br.my_pet_stock.persistence.UserAccountRepository;
import com.br.my_pet_stock.utils.ProductOperationResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private UserAccountRepository userRepo;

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
    @PostMapping(consumes = MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Product>> createProduct(
            @RequestPart("productRequest") ProductRequestDto productRequest,
            @RequestPart("image") MultipartFile image) {
        ProductOperationResult result = productService.createProduct(productRequest, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(result.getProduct(), result.getWarnings()));
    }


    @PutMapping(consumes = MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @RequestPart("productRequest") ProductRequestDto productRequest,
            @RequestPart("image") MultipartFile image) {
        ProductOperationResult result = productService.updateProduct(productRequest, image);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(result.getProduct(), result.getWarnings()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}

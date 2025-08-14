package com.br.my_pet_stock.business;

import com.br.my_pet_stock.domain.DTO.request.ProductRequestDto;
import com.br.my_pet_stock.domain.entities.Product;
import com.br.my_pet_stock.persistence.ProductRepository;
import com.br.my_pet_stock.security.jwt.CurrentUser;
import com.br.my_pet_stock.utils.ProductOperationResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CurrentUser currentUser;
    @Autowired
    private UploadService uploadService;

    private final Logger logger = LoggerFactory.getLogger(ProductService.class);

    public List<Product> getAllProducts() {
        return productRepository.findAllByUser(currentUser.getId());
    }

    public ProductOperationResult createProduct(ProductRequestDto request, MultipartFile image) {
        List<String> warnings = new ArrayList<>();

        Product product = new Product();
        product.setName(request.name());
        product.setTotalQuantity(request.totalQuantity());
        product.setQuantityPerDay(request.quantityPerDay());
        product.setNotifyWindowInDays(request.notifyWindowInDays());
        product.setUser(currentUser.getUser());
        if (image != null) {
            try {
                Path path = uploadService.uploadFile(image);
                product.setImgPath(path.toString());
            } catch (IOException e)
            {
                logger.error("Failed to upload image: {}", e.getMessage());
                warnings.add("Failed to upload image");
            }
        }

        productRepository.save(product);
        return new ProductOperationResult(product, warnings);
    }

    public Product getProductById(UUID id) {
        return productRepository.findByIdAndUser(id, currentUser.getId()).orElseThrow(() -> new NoSuchElementException("No product found with id: " + id));
    }

    public ProductOperationResult updateProduct(ProductRequestDto request, MultipartFile image) {
        if (request.id() == null) {
            throw new NoSuchElementException("Product ID must be provided for update.");
        }
        List<String> warnings = new ArrayList<>();

        Product existingProduct = productRepository.findById(request.id()).orElseThrow(() -> new NoSuchElementException("No product found with id: " + request.id()));
        existingProduct.setName(request.name() != null ? request.name() : existingProduct.getName());
        existingProduct.setTotalQuantity(request.totalQuantity() != null ? request.totalQuantity() : existingProduct.getTotalQuantity());
        existingProduct.setQuantityPerDay(request.quantityPerDay() != null ? request.quantityPerDay() : existingProduct.getQuantityPerDay());
        existingProduct.setNotifyWindowInDays(request.notifyWindowInDays() != null ? request.notifyWindowInDays() : existingProduct.getNotifyWindowInDays());
        existingProduct.setEndDate();
        existingProduct.setNotifyDate();
        if (image != null) {
            try {
                Path path = uploadService.uploadFile(image);
                existingProduct.setImgPath(path.toString());
            } catch (IOException e)
            {
                logger.error("Failed to upload image: {}", e.getMessage());
                warnings.add("Failed to upload image");
            }
        }
        productRepository.save(existingProduct);
        return new ProductOperationResult(
                existingProduct,
                warnings
        );
    }

    public void deleteProduct(UUID id) {
        Product pro = productRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No product found with id: " + id));
        if (pro != null) {
            if (pro.getImgPath() != null && !pro.getImgPath().isEmpty()) {
                try {
                    uploadService.deleteFile(pro.getImgPath());
                } catch (IOException e) {
                    logger.error("Failed to delete product image: {}", e.getMessage());
                }
            }
            productRepository.deleteById(id);
        }

    }
}

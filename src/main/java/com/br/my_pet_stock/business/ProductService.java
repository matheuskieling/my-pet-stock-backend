package com.br.my_pet_stock.business;

import com.br.my_pet_stock.domain.DTO.request.ProductRequestDto;
import com.br.my_pet_stock.domain.entities.Product;
import com.br.my_pet_stock.persistence.ProductRepository;
import com.br.my_pet_stock.security.jwt.CurrentUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CurrentUser currentUser;

    public List<Product> getAllProducts() {
        return productRepository.findAllByUser(currentUser.getId());
    }

    public Product createProduct(ProductRequestDto request) {

        Product product = new Product();
        product.setName(request.name());
        product.setTotalQuantity(request.totalQuantity());
        product.setQuantityPerDay(request.quantityPerDay());
        product.setNotifyWindowInDays(request.notifyWindowInDays());

        productRepository.save(product);
        return product;
    }

    public Product getProductById(UUID id) {
        return productRepository.findByIdAndUser(id, currentUser.getId()).orElseThrow(() -> new NoSuchElementException("No product found with id: " + id));
    }

    public Product updateProduct(UUID id, ProductRequestDto request) {
        Product existingProduct = productRepository.findById(id).orElse(null);
        if (existingProduct == null) {
            return null;
        }
        existingProduct.setName(request.name() != null ? request.name() : existingProduct.getName());
        existingProduct.setTotalQuantity(request.totalQuantity() != null ? request.totalQuantity() : existingProduct.getTotalQuantity());
        existingProduct.setQuantityPerDay(request.quantityPerDay() != null ? request.quantityPerDay() : existingProduct.getQuantityPerDay());
        existingProduct.setNotifyWindowInDays(request.notifyWindowInDays() != null ? request.notifyWindowInDays() : existingProduct.getNotifyWindowInDays());
        existingProduct.setEndDate();
        existingProduct.setNotifyDate();
        productRepository.save(existingProduct);
        return existingProduct;
    }

    public Boolean deleteProduct(UUID id) {
        if (!productRepository.existsById(id)) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }
}

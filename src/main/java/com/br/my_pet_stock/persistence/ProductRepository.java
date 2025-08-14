package com.br.my_pet_stock.persistence;

import com.br.my_pet_stock.domain.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    @Query("SELECT p FROM Product p WHERE p.id = :id AND p.user.id = :userId")
    Optional<Product> findByIdAndUser(UUID id, UUID userId);

    @Query("SELECT p FROM Product p WHERE p.user.id = :userId")
    List<Product> findAllByUser(UUID userId);
}

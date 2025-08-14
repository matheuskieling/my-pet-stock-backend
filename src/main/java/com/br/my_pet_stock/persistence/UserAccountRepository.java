package com.br.my_pet_stock.persistence;

import com.br.my_pet_stock.domain.entities.Product;
import com.br.my_pet_stock.domain.entities.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository extends JpaRepository<UserAccount, UUID> {
    Optional<UserAccount> findByUsername(String username);
    boolean existsByUsername(String username);
}

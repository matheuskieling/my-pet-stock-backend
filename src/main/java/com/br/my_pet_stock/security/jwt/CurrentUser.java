package com.br.my_pet_stock.security.jwt;

import com.br.my_pet_stock.domain.entities.UserAccount;
import com.br.my_pet_stock.persistence.UserAccountRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.UUID;

@Component
@RequestScope
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CurrentUser {

    @Autowired
    private UserAccountRepository userAccountRepository;

    private UUID id;
    private String username;

    public UserAccount getUser() {
        return userAccountRepository.findById(id).orElseThrow(() -> new IllegalStateException("User not found with id: " + id));
    }
}

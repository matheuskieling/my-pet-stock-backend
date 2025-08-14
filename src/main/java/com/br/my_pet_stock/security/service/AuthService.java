package com.br.my_pet_stock.security.service;

import com.br.my_pet_stock.domain.DTO.request.AuthRequest;
import com.br.my_pet_stock.domain.entities.UserAccount;
import com.br.my_pet_stock.persistence.UserAccountRepository;
import com.br.my_pet_stock.security.password.Pbkdf2PasswordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserAccountRepository userRepo;
    private final Pbkdf2PasswordService passwordService;

    public AuthService(UserAccountRepository userRepo, Pbkdf2PasswordService passwordService) {
        this.userRepo = userRepo;
        this.passwordService = passwordService;
    }

    @Transactional
    public void register(AuthRequest req) {
        if (userRepo.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        String salt = passwordService.generateSalt();
        String hash = passwordService.hash(req.getPassword().toCharArray(), salt);
        UserAccount user = UserAccount.builder()
                .username(req.getUsername())
                .salt(salt)
                .passwordHash(hash)
                .build();
        userRepo.save(user);
    }

    public UserAccount authenticate(AuthRequest req) {
        var user = userRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        boolean ok = passwordService.matches(req.getPassword().toCharArray(), user.getSalt(), user.getPasswordHash());
        if (!ok) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return user;
    }
}

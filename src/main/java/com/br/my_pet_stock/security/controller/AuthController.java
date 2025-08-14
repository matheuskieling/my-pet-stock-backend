package com.br.my_pet_stock.security.controller;

import com.br.my_pet_stock.domain.DTO.request.AuthRequest;
import com.br.my_pet_stock.domain.DTO.response.ApiResponse;
import com.br.my_pet_stock.domain.DTO.response.AuthResponse;
import com.br.my_pet_stock.domain.entities.UserAccount;
import com.br.my_pet_stock.security.jwt.JwtService;
import com.br.my_pet_stock.security.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthRequest request) {
        authService.register(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest request) {
        UserAccount user = authService.authenticate(request);
        String token = jwtService.generate(user.getUsername());
        AuthResponse response = new AuthResponse(token, user.getId());
        return ResponseEntity.ok(ApiResponse.success(response, new ArrayList<>()));
    }
}

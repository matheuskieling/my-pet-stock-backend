package com.br.my_pet_stock.security.filter;

import com.br.my_pet_stock.persistence.UserAccountRepository;
import com.br.my_pet_stock.security.jwt.CurrentUser;
import com.br.my_pet_stock.security.jwt.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserAccountRepository userRepo;
    private final CurrentUser currentUser;

    public JwtAuthenticationFilter(JwtService jwtService, UserAccountRepository userRepo, CurrentUser currentUser) {
        this.jwtService = jwtService;
        this.userRepo = userRepo;
        this.currentUser = currentUser;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (jwtService.validate(token)) {
                String username = jwtService.extractUsername(token);
                var userOpt = userRepo.findByUsername(username);
                if (userOpt.isPresent()) {
                    currentUser.setUsername(username);
                    currentUser.setId(userOpt.get().getId());
                    var auth = new UsernamePasswordAuthenticationToken(username, null, null);
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }
        chain.doFilter(request, response);
    }
}
package com.br.my_pet_stock.security.jwt;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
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

    private UUID id;
    private String username;
}

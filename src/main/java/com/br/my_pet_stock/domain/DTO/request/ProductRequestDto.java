package com.br.my_pet_stock.domain.DTO.request;

import java.util.UUID;

public record ProductRequestDto(
        UUID id,
        String name,
        Long totalQuantity,
        Long quantityPerDay,
        Long notifyWindowInDays
) { }

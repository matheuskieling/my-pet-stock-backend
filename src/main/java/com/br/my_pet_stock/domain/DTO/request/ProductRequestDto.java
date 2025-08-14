package com.br.my_pet_stock.domain.DTO.request;

public record ProductRequestDto(
        String name,
        Long totalQuantity,
        Long quantityPerDay,
        Long notifyWindowInDays
) { }

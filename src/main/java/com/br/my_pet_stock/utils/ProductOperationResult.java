package com.br.my_pet_stock.utils;

import com.br.my_pet_stock.domain.entities.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductOperationResult {
    Product product;
    List<String> warnings;
}

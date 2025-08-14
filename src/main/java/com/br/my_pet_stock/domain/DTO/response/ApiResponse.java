package com.br.my_pet_stock.domain.DTO.response;

import com.br.my_pet_stock.exception.ApiErrorResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ApiResponse<T> {
    private T data;
    private Boolean success;
    private ApiErrorResponse error;
    private List<String> warnings;

    public static <T> ApiResponse<T> success(T entity, List<String> warnings) {
        return new ApiResponse<>(entity, true, null, warnings);
    }
}

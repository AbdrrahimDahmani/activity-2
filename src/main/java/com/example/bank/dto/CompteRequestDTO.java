package com.example.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class CompteRequestDTO {
    @NotBlank
    private String type;
    @NotNull
    @PositiveOrZero
    private Double solde;
    @NotBlank
    private String status;
}

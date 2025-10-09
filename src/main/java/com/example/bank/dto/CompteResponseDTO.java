package com.example.bank.dto;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CompteResponseDTO {
    Long id;
    String type;
    Double solde;
    String status;
    LocalDateTime createdAt;
}

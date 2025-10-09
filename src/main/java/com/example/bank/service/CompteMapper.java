package com.example.bank.service;

import com.example.bank.dto.CompteRequestDTO;
import com.example.bank.dto.CompteResponseDTO;
import com.example.bank.entities.Compte;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CompteMapper {
    public CompteResponseDTO toDto(Compte compte) {
        if (compte == null) {
            return null;
        }
        return CompteResponseDTO.builder()
                .id(compte.getId())
                .type(compte.getType())
                .solde(compte.getSolde())
                .status(compte.getStatus())
                .createdAt(compte.getCreatedAt())
                .build();
    }

    public Compte fromRequest(CompteRequestDTO request) {
        if (request == null) {
            return null;
        }
        return Compte.builder()
                .type(request.getType())
                .solde(request.getSolde())
                .status(request.getStatus())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public void updateEntity(Compte compte, CompteRequestDTO request) {
        if (compte == null || request == null) {
            return;
        }
        compte.setType(request.getType());
        compte.setSolde(request.getSolde());
        compte.setStatus(request.getStatus());
    }
}

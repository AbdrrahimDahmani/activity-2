package com.example.bank.service;

import com.example.bank.dto.CompteRequestDTO;
import com.example.bank.dto.CompteResponseDTO;

import java.util.List;

public interface CompteService {
    List<CompteResponseDTO> findAll();
    CompteResponseDTO findById(Long id);
    CompteResponseDTO create(CompteRequestDTO request);
    CompteResponseDTO update(Long id, CompteRequestDTO request);
    void delete(Long id);
}

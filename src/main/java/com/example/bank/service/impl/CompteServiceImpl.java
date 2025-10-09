package com.example.bank.service.impl;

import com.example.bank.dto.CompteRequestDTO;
import com.example.bank.dto.CompteResponseDTO;
import com.example.bank.entities.Compte;
import com.example.bank.repositories.CompteRepository;
import com.example.bank.service.CompteMapper;
import com.example.bank.service.CompteService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> findAll() {
        return compteRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompteResponseDTO findById(Long id) {
        return compteRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Compte not found"));
    }

    @Override
    public CompteResponseDTO create(CompteRequestDTO request) {
        Compte compte = mapper.fromRequest(request);
        Compte saved = compteRepository.save(compte);
        return mapper.toDto(saved);
    }

    @Override
    public CompteResponseDTO update(Long id, CompteRequestDTO request) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Compte not found"));
        mapper.updateEntity(compte, request);
        return mapper.toDto(compteRepository.save(compte));
    }

    @Override
    public void delete(Long id) {
        if (!compteRepository.existsById(id)) {
            throw new EntityNotFoundException("Compte not found");
        }
        compteRepository.deleteById(id);
    }
}

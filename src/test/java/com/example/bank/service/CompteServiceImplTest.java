package com.example.bank.service;

import com.example.bank.dto.CompteRequestDTO;
import com.example.bank.dto.CompteResponseDTO;
import com.example.bank.entities.Compte;
import com.example.bank.repositories.CompteRepository;
import com.example.bank.service.impl.CompteServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CompteServiceImplTest {

    private CompteRepository compteRepository;
    private CompteMapper mapper;
    private CompteService compteService;

    @BeforeEach
    void setUp() {
        compteRepository = Mockito.mock(CompteRepository.class);
        mapper = new CompteMapper();
        compteService = new CompteServiceImpl(compteRepository, mapper);
    }

    @Test
    void shouldReturnAllComptes() {
        Compte compte = Compte.builder()
                .id(1L)
                .type("COURANT")
                .solde(1000.0)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();
        when(compteRepository.findAll()).thenReturn(List.of(compte));

        List<CompteResponseDTO> result = compteService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(1L);
    }

    @Test
    void shouldCreateCompte() {
        CompteRequestDTO request = new CompteRequestDTO();
        request.setType("COURANT");
        request.setSolde(500.0);
        request.setStatus("ACTIVE");

        Compte saved = Compte.builder()
                .id(1L)
                .type("COURANT")
                .solde(500.0)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        when(compteRepository.save(any(Compte.class))).thenReturn(saved);

        CompteResponseDTO response = compteService.create(request);

        assertThat(response.getId()).isEqualTo(1L);
        verify(compteRepository).save(any(Compte.class));
    }

    @Test
    void shouldThrowWhenCompteMissing() {
        when(compteRepository.findById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> compteService.findById(1L))
                .isInstanceOf(EntityNotFoundException.class);
    }
}

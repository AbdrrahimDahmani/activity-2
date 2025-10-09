package com.example.bank.web;

import com.example.bank.dto.CompteRequestDTO;
import com.example.bank.dto.CompteResponseDTO;
import com.example.bank.service.CompteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteRestController {

    private final CompteService compteService;

    @GetMapping
    public List<CompteResponseDTO> getComptes() {
        return compteService.findAll();
    }

    @GetMapping("/{id}")
    public CompteResponseDTO getCompte(@PathVariable Long id) {
        return compteService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompteResponseDTO create(@Valid @RequestBody CompteRequestDTO request) {
        return compteService.create(request);
    }

    @PutMapping("/{id}")
    public CompteResponseDTO update(@PathVariable Long id, @Valid @RequestBody CompteRequestDTO request) {
        return compteService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        compteService.delete(id);
    }
}

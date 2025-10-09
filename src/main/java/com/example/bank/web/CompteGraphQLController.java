package com.example.bank.web;

import com.example.bank.dto.CompteRequestDTO;
import com.example.bank.dto.CompteResponseDTO;
import com.example.bank.service.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CompteGraphQLController {

    private final CompteService compteService;

    @QueryMapping
    public List<CompteResponseDTO> comptes() {
        return compteService.findAll();
    }

    @QueryMapping
    public CompteResponseDTO compte(@Argument Long id) {
        return compteService.findById(id);
    }

    @MutationMapping
    public CompteResponseDTO createCompte(@Argument("request") CompteRequestDTO request) {
        return compteService.create(request);
    }

    @MutationMapping
    public CompteResponseDTO updateCompte(@Argument Long id, @Argument("request") CompteRequestDTO request) {
        return compteService.update(id, request);
    }

    @MutationMapping
    public Boolean deleteCompte(@Argument Long id) {
        compteService.delete(id);
        return true;
    }
}

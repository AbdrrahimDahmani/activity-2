package com.example.bank;

import com.example.bank.entities.Compte;
import com.example.bank.repositories.CompteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void shouldSaveAndFindCompte() {
        Compte compte = Compte.builder()
                .type("COURANT")
                .solde(1500.0)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        Compte saved = compteRepository.save(compte);

        assertThat(saved.getId()).isNotNull();
        Compte found = compteRepository.findById(saved.getId()).orElseThrow();
        assertThat(found.getType()).isEqualTo("COURANT");
        assertThat(found.getSolde()).isEqualTo(1500.0);
    }

    @Test
    void shouldFindByType() {
        Compte courant = Compte.builder()
                .type("COURANT")
                .solde(800.0)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();
        Compte epargne = Compte.builder()
                .type("EPARGNE")
                .solde(1200.0)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        compteRepository.saveAll(List.of(courant, epargne));

        List<Compte> comptes = compteRepository.findByType("COURANT");
        assertThat(comptes).hasSize(1);
        assertThat(comptes.get(0).getType()).isEqualTo("COURANT");
    }
}

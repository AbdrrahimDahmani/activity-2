package com.example.bank;

import com.example.bank.entities.Compte;
import com.example.bank.repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BankDataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(BankDataInitializer.class);
    private final CompteRepository compteRepository;

    @Override
    public void run(String... args) {
        if (compteRepository.count() == 0) {
            List<Compte> comptes = List.of(
                    Compte.builder().type("COURANT").solde(1200.0).status("ACTIVE").createdAt(LocalDateTime.now()).build(),
                    Compte.builder().type("EPARGNE").solde(8500.0).status("ACTIVE").createdAt(LocalDateTime.now()).build(),
                    Compte.builder().type("COURANT").solde(300.0).status("SUSPENDED").createdAt(LocalDateTime.now()).build()
            );
            compteRepository.saveAll(comptes);
            log.info("Sample comptes initialized");
        }
    }
}

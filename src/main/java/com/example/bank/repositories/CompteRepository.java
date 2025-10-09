package com.example.bank.repositories;

import com.example.bank.entities.Compte;
import com.example.bank.web.projections.CompteProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource(excerptProjection = CompteProjection.class)
public interface CompteRepository extends JpaRepository<Compte, Long> {
    @RestResource(path = "byType")
    List<Compte> findByType(String type);
}

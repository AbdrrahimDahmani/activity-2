package com.example.bank.web.projections;

import com.example.bank.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

import java.time.LocalDateTime;

@Projection(name = "partial", types = Compte.class)
public interface CompteProjection {
    Long getId();
    Double getSolde();
    LocalDateTime getCreatedAt();
}

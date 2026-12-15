package com.pwa.stock.dto;

import com.pwa.stock.entity.TypeMouvement;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** DTO : ce que le client envoie pour enregistrer un mouvement. */
public record MouvementRequest(
        @NotNull Long produitId,
        @NotNull TypeMouvement type,
        @Positive(message = "La quantite doit etre > 0") int quantite,
        @Size(max = 100) String motif) { }

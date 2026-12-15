package com.pwa.stock.dto;

import com.pwa.stock.entity.Produit;
import java.math.BigDecimal;
import java.util.List;

/** Donnees agregees du tableau de bord. */
public record DashboardDto(long nbProduits, long nbCategories, long totalPieces,
                           BigDecimal valeurStock, List<Produit> alertes) { }

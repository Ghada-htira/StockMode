package com.pwa.stock.repository;

import com.pwa.stock.entity.Produit;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByNomContainingIgnoreCase(String mot);

    List<Produit> findByCategorieId(Long categorieId);

    boolean existsByReference(String reference);

    // Sert a refuser la suppression d'une categorie qui contient des produits
    boolean existsByCategorieId(Long categorieId);

    // Requete JPQL : produits sous le seuil
    @Query("SELECT p FROM Produit p WHERE p.quantite <= p.seuilAlerte ORDER BY p.quantite")
    List<Produit> findProduitsEnAlerte();

    // Valeur totale du stock au prix d'achat
    @Query("SELECT COALESCE(SUM(p.quantite * p.prixAchat), 0) FROM Produit p")
    BigDecimal valeurStock();
}

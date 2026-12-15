package com.pwa.stock.repository;

import com.pwa.stock.entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    boolean existsByNomIgnoreCase(String nom);

    // utilise pour la modification : le nom ne doit pas appartenir a une AUTRE categorie
    boolean existsByNomIgnoreCaseAndIdNot(String nom, Long id);
}

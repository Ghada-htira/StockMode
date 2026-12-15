package com.pwa.stock.service;

import com.pwa.stock.entity.Categorie;
import com.pwa.stock.exception.RegleMetierException;
import com.pwa.stock.exception.ResourceNotFoundException;
import com.pwa.stock.repository.CategorieRepository;
import com.pwa.stock.repository.ProduitRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Couche metier des categories (CRUD complet - partie obligatoire 8.1). */
@Service
public class CategorieService {

    private final CategorieRepository categorieRepo;
    private final ProduitRepository produitRepo;

    public CategorieService(CategorieRepository categorieRepo, ProduitRepository produitRepo) {
        this.categorieRepo = categorieRepo;
        this.produitRepo = produitRepo;
    }

    public List<Categorie> lister() {
        return categorieRepo.findAll(Sort.by("nom"));
    }

    public Categorie trouver(Long id) {
        return categorieRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categorie " + id + " introuvable"));
    }

    @Transactional
    public Categorie creer(Categorie c) {
        if (categorieRepo.existsByNomIgnoreCase(c.getNom()))
            throw new RegleMetierException("La categorie " + c.getNom() + " existe deja");
        c.setId(null);
        return categorieRepo.save(c);
    }

    @Transactional
    public Categorie modifier(Long id, Categorie donnees) {
        Categorie c = trouver(id);
        if (categorieRepo.existsByNomIgnoreCaseAndIdNot(donnees.getNom(), id))
            throw new RegleMetierException("La categorie " + donnees.getNom() + " existe deja");
        c.setNom(donnees.getNom());
        c.setDescription(donnees.getDescription());
        return c;
    }

    @Transactional
    public void supprimer(Long id) {
        Categorie c = trouver(id);
        if (produitRepo.existsByCategorieId(id))
            throw new RegleMetierException("Impossible de supprimer la categorie " + c.getNom()
                    + " : elle contient des produits");
        categorieRepo.delete(c);
    }
}

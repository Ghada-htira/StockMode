package com.pwa.stock.service;

import com.pwa.stock.entity.Categorie;
import com.pwa.stock.entity.Produit;
import com.pwa.stock.entity.Taille;
import com.pwa.stock.exception.RegleMetierException;
import com.pwa.stock.exception.ResourceNotFoundException;
import com.pwa.stock.repository.CategorieRepository;
import com.pwa.stock.repository.ProduitRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Couche metier des produits. */
@Service
public class ProduitService {

    private final ProduitRepository produitRepo;
    private final CategorieRepository categorieRepo;

    public ProduitService(ProduitRepository produitRepo, CategorieRepository categorieRepo) {
        this.produitRepo = produitRepo;
        this.categorieRepo = categorieRepo;
    }

    /** Liste avec recherche par nom (q) + filtres optionnels categorie et taille. */
    public List<Produit> lister(String recherche, Long categorieId, Taille taille) {
        List<Produit> liste = (recherche == null || recherche.isBlank())
                ? produitRepo.findAll()
                : produitRepo.findByNomContainingIgnoreCase(recherche.trim());
        return liste.stream()
                .filter(p -> categorieId == null || p.getCategorie().getId().equals(categorieId))
                .filter(p -> taille == null || p.getTaille() == taille)
                .toList();
    }

    public List<Produit> lister(String recherche) {
        return lister(recherche, null, null);
    }

    public Produit trouver(Long id) {
        return produitRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit " + id + " introuvable"));
    }

    @Transactional
    public Produit creer(Produit p) {
        if (produitRepo.existsByReference(p.getReference()))
            throw new RegleMetierException("La reference " + p.getReference() + " existe deja");
        if (p.getPrixVente().compareTo(p.getPrixAchat()) < 0)
            throw new RegleMetierException("Le prix de vente doit etre >= au prix d'achat");
        p.setId(null); // force un INSERT
        p.setCategorie(chargerCategorie(p.getCategorie().getId()));
        return produitRepo.save(p);
    }

    @Transactional
    public Produit modifier(Long id, Produit donnees) {
        Produit p = trouver(id);
        if (donnees.getPrixVente().compareTo(donnees.getPrixAchat()) < 0)
            throw new RegleMetierException("Le prix de vente doit etre >= au prix d'achat");
        p.setNom(donnees.getNom());
        p.setTaille(donnees.getTaille());
        p.setCouleur(donnees.getCouleur());
        p.setPrixAchat(donnees.getPrixAchat());
        p.setPrixVente(donnees.getPrixVente());
        p.setSeuilAlerte(donnees.getSeuilAlerte());
        p.setCategorie(chargerCategorie(donnees.getCategorie().getId()));
        // La QUANTITE n'est PAS modifiable ici : elle ne change que par un mouvement.
        // Dirty checking : pas besoin de save().
        return p;
    }

    @Transactional
    public void supprimer(Long id) {
        produitRepo.delete(trouver(id));
    }

    private Categorie chargerCategorie(Long id) {
        return categorieRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categorie " + id + " introuvable"));
    }
}

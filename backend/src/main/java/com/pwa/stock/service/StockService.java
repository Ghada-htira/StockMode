package com.pwa.stock.service;

import com.pwa.stock.dto.DashboardDto;
import com.pwa.stock.dto.MouvementRequest;
import com.pwa.stock.entity.MouvementStock;
import com.pwa.stock.entity.Produit;
import com.pwa.stock.exception.RegleMetierException;
import com.pwa.stock.exception.ResourceNotFoundException;
import com.pwa.stock.repository.MouvementStockRepository;
import com.pwa.stock.repository.ProduitRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Regle centrale du TP : un mouvement met a jour le stock de facon atomique. */
@Service
public class StockService {

    private final ProduitRepository produitRepo;
    private final MouvementStockRepository mouvementRepo;

    public StockService(ProduitRepository produitRepo, MouvementStockRepository mouvementRepo) {
        this.produitRepo = produitRepo;
        this.mouvementRepo = mouvementRepo;
    }

    /*
     * @Transactional : mise a jour du produit + insertion du mouvement = UNE transaction.
     * En cas d'exception, TOUT est annule (rollback).
     */
    @Transactional
    public MouvementStock enregistrer(MouvementRequest req) {
        Produit p = produitRepo.findById(req.produitId())
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable"));

        int nouvelleQte = switch (req.type()) {
            case ENTREE -> p.getQuantite() + req.quantite();
            case SORTIE -> {
                if (req.quantite() > p.getQuantite())
                    throw new RegleMetierException("Stock insuffisant pour " + p.getReference()
                            + " : disponible " + p.getQuantite() + ", demande " + req.quantite());
                yield p.getQuantite() - req.quantite();
            }
        };
        p.setQuantite(nouvelleQte);

        MouvementStock m = new MouvementStock();
        m.setProduit(p);
        m.setType(req.type());
        m.setQuantite(req.quantite());
        m.setMotif(req.motif());
        return mouvementRepo.save(m); // @PrePersist remplit la date
    }

    public List<MouvementStock> historique(Long produitId) {
        return produitId == null ? mouvementRepo.findTop20ByOrderByDateMouvementDesc()
                : mouvementRepo.findByProduitIdOrderByDateMouvementDesc(produitId);
    }

    public DashboardDto tableauDeBord(long nbCategories) {
        List<Produit> tous = produitRepo.findAll();
        long pieces = tous.stream().mapToLong(Produit::getQuantite).sum();
        return new DashboardDto(tous.size(), nbCategories, pieces,
                produitRepo.valeurStock(), produitRepo.findProduitsEnAlerte());
    }
}

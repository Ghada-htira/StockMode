package com.pwa.stock.controller;

import com.pwa.stock.entity.Produit;
import com.pwa.stock.entity.Taille;
import com.pwa.stock.service.ProduitService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) { this.service = service; }

    // GET /api/produits?q=jean&categorieId=2&taille=L -> liste (tous les parametres sont optionnels)
    @GetMapping
    public List<Produit> lister(@RequestParam(required = false) String q,
                                @RequestParam(required = false) Long categorieId,
                                @RequestParam(required = false) Taille taille) {
        return service.lister(q, categorieId, taille);
    }

    // GET /api/produits/3 -> un produit (404 si absent)
    @GetMapping("/{id}")
    public Produit un(@PathVariable Long id) { return service.trouver(id); }

    // POST /api/produits -> creation (201)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produit creer(@Valid @RequestBody Produit p) { return service.creer(p); }

    // PUT /api/produits/3 -> modification
    @PutMapping("/{id}")
    public Produit modifier(@PathVariable Long id, @Valid @RequestBody Produit p) {
        return service.modifier(id, p);
    }

    // DELETE /api/produits/3 -> 204
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) { service.supprimer(id); }
}

package com.pwa.stock.controller;

import com.pwa.stock.entity.Categorie;
import com.pwa.stock.service.CategorieService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
public class CategorieController {

    private final CategorieService service;

    public CategorieController(CategorieService service) { this.service = service; }

    @GetMapping
    public List<Categorie> lister() { return service.lister(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categorie creer(@Valid @RequestBody Categorie c) { return service.creer(c); }

    // PUT /api/categories/3 -> modification
    @PutMapping("/{id}")
    public Categorie modifier(@PathVariable Long id, @Valid @RequestBody Categorie c) {
        return service.modifier(id, c);
    }

    // DELETE /api/categories/3 -> 204, ou 400 si la categorie contient des produits
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) { service.supprimer(id); }
}

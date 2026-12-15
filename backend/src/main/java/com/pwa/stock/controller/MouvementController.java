package com.pwa.stock.controller;

import com.pwa.stock.dto.MouvementRequest;
import com.pwa.stock.entity.MouvementStock;
import com.pwa.stock.service.StockService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mouvements")
public class MouvementController {

    private final StockService stock;

    public MouvementController(StockService stock) { this.stock = stock; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MouvementStock enregistrer(@Valid @RequestBody MouvementRequest req) {
        return stock.enregistrer(req);
    }

    // GET /api/mouvements?produitId=2 (sans parametre : 20 derniers mouvements)
    @GetMapping
    public List<MouvementStock> historique(@RequestParam(required = false) Long produitId) {
        return stock.historique(produitId);
    }
}

package com.pwa.stock.controller;

import com.pwa.stock.dto.DashboardDto;
import com.pwa.stock.repository.CategorieRepository;
import com.pwa.stock.service.StockService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final StockService stock;
    private final CategorieRepository categories;

    public DashboardController(StockService stock, CategorieRepository categories) {
        this.stock = stock;
        this.categories = categories;
    }

    @GetMapping
    public DashboardDto get() { return stock.tableauDeBord(categories.count()); }
}

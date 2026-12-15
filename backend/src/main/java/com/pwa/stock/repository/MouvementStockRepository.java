package com.pwa.stock.repository;

import com.pwa.stock.entity.MouvementStock;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MouvementStockRepository extends JpaRepository<MouvementStock, Long> {

    List<MouvementStock> findByProduitIdOrderByDateMouvementDesc(Long produitId);

    List<MouvementStock> findTop20ByOrderByDateMouvementDesc();
}

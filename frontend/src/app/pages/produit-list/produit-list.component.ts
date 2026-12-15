import { Component, OnInit, inject, signal, computed } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { DecimalPipe } from '@angular/common';
import { ProduitService } from '../../services/produit.service';
import { CategorieService } from '../../services/categorie.service';
import { Categorie, Produit } from '../../models/models';

@Component({
  selector: 'app-produit-list',
  imports: [RouterLink, FormsModule, DecimalPipe],
  templateUrl: './produit-list.component.html',
})
export class ProduitListComponent implements OnInit {
  private service = inject(ProduitService);
  private categorieService = inject(CategorieService);

  produits = signal<Produit[]>([]);
  categories = signal<Categorie[]>([]);
  tailles = ['XS', 'S', 'M', 'L', 'XL', 'XXL'];

  // Filtres liés aux champs par [(ngModel)]
  recherche = '';
  taille = '';
  categorieId = 0;

  erreur = signal('');
  nbAlertes = computed(() => this.produits().filter(p => p.enAlerte).length);

  ngOnInit(): void {
    this.categorieService.getAll().subscribe(c => this.categories.set(c));
    this.charger();
  }

  charger(): void {
    this.erreur.set('');
    this.service
      .getAll({
        q: this.recherche.trim(),
        taille: this.taille,
        categorieId: this.categorieId || undefined,
      })
      .subscribe({
        next: liste => this.produits.set(liste),
        error: () => this.erreur.set("Impossible de joindre l'API (serveur démarré ?)"),
      });
  }

  reinitialiser(): void {
    this.recherche = '';
    this.taille = '';
    this.categorieId = 0;
    this.charger();
  }

  supprimer(p: Produit): void {
    if (!confirm(`Supprimer ${p.reference} ?`)) return;
    this.service.delete(p.id!).subscribe({
      next: () => this.charger(),
      error: err => this.erreur.set(err.error?.message ?? 'Suppression impossible'),
    });
  }
}

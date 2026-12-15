import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CategorieService } from '../../services/categorie.service';
import { Categorie } from '../../models/models';

@Component({
  selector: 'app-categories',
  imports: [FormsModule],
  templateUrl: './categories.component.html',
})
export class CategoriesComponent implements OnInit {
  private service = inject(CategorieService);

  categories = signal<Categorie[]>([]);
  message = signal<{ ok: boolean; texte: string } | null>(null);

  // Formulaire d'ajout
  nouvelle: Categorie = { nom: '', description: '' };

  // Édition en ligne : copie de la catégorie en cours de modification
  enEdition: Categorie | null = null;

  ngOnInit(): void {
    this.charger();
  }

  charger(): void {
    this.service.getAll().subscribe({
      next: c => this.categories.set(c),
      error: () => this.erreur("Impossible de joindre l'API (serveur démarré ?)"),
    });
  }

  ajouter(): void {
    if (!this.nouvelle.nom.trim()) return;
    this.service.create({ nom: this.nouvelle.nom.trim(), description: this.nouvelle.description }).subscribe({
      next: () => {
        this.nouvelle = { nom: '', description: '' };
        this.ok('Catégorie créée.');
        this.charger();
      },
      error: err => this.erreur(err.error?.message ?? 'Création impossible'),
    });
  }

  editer(c: Categorie): void {
    this.enEdition = { ...c };
  }

  annuler(): void {
    this.enEdition = null;
  }

  enregistrer(): void {
    const e = this.enEdition;
    if (!e || !e.nom.trim()) return;
    this.service.update(e.id!, { nom: e.nom.trim(), description: e.description }).subscribe({
      next: () => {
        this.enEdition = null;
        this.ok('Catégorie modifiée.');
        this.charger();
      },
      error: err => this.erreur(err.error?.message ?? 'Modification impossible'),
    });
  }

  supprimer(c: Categorie): void {
    if (!confirm(`Supprimer la catégorie ${c.nom} ?`)) return;
    this.service.delete(c.id!).subscribe({
      next: () => {
        this.ok('Catégorie supprimée.');
        this.charger();
      },
      // ex. 400 "Impossible de supprimer la categorie ... elle contient des produits"
      error: err => this.erreur(err.error?.message ?? 'Suppression impossible'),
    });
  }

  private ok(texte: string): void {
    this.message.set({ ok: true, texte });
  }

  private erreur(texte: string): void {
    this.message.set({ ok: false, texte });
  }
}

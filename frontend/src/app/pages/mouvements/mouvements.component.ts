import { Component, OnInit, inject, signal } from '@angular/core';
import { DatePipe } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { MouvementService } from '../../services/mouvement.service';
import { ProduitService } from '../../services/produit.service';
import { MouvementStock, Produit, TypeMouvement } from '../../models/models';

@Component({
  selector: 'app-mouvements',
  imports: [ReactiveFormsModule, DatePipe],
  templateUrl: './mouvements.component.html',
})
export class MouvementsComponent implements OnInit {
  private fb = inject(FormBuilder);
  private mouvementService = inject(MouvementService);
  private produitService = inject(ProduitService);

  produits = signal<Produit[]>([]);
  historique = signal<MouvementStock[]>([]);
  message = signal<{ ok: boolean; texte: string } | null>(null);

  form = this.fb.nonNullable.group({
    produitId: [0, Validators.min(1)],
    type: ['SORTIE' as TypeMouvement, Validators.required],
    quantite: [1, [Validators.required, Validators.min(1)]],
    motif: ['Vente en caisse'],
  });

  ngOnInit(): void {
    this.chargerProduits();
    this.rafraichir();
  }

  chargerProduits(): void {
    this.produitService.getAll().subscribe(p => this.produits.set(p));
  }

  rafraichir(): void {
    this.mouvementService.historique().subscribe(h => this.historique.set(h));
  }

  valider(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.mouvementService.enregistrer(this.form.getRawValue()).subscribe({
      next: m => {
        this.message.set({
          ok: true,
          texte: `${m.type} de ${m.quantite} enregistrée : stock = ${m.produit.quantite}`,
        });
        this.form.patchValue({ quantite: 1 });
        this.chargerProduits();
        this.rafraichir();
      },
      // ex. 400 "Stock insuffisant..." renvoyé par le back
      error: err => this.message.set({ ok: false, texte: err.error?.message ?? 'Erreur' }),
    });
  }
}

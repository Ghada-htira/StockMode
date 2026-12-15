import { Component, OnInit, inject, signal } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ProduitService } from '../../services/produit.service';
import { CategorieService } from '../../services/categorie.service';
import { Categorie, Produit } from '../../models/models';

@Component({
  selector: 'app-produit-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './produit-form.component.html',
})
export class ProduitFormComponent implements OnInit {
  private fb = inject(FormBuilder);
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private produitService = inject(ProduitService);
  private categorieService = inject(CategorieService);

  tailles = ['XS', 'S', 'M', 'L', 'XL', 'XXL'];
  categories = signal<Categorie[]>([]);
  id: number | null = null; // null = création, sinon modification
  erreurServeur = signal('');

  form = this.fb.nonNullable.group({
    reference: ['', [Validators.required, Validators.maxLength(30)]],
    nom: ['', Validators.required],
    taille: ['M', Validators.required],
    couleur: ['', Validators.required],
    prixAchat: [0, [Validators.required, Validators.min(0)]],
    prixVente: [0, [Validators.required, Validators.min(0.001)]],
    quantite: [0, [Validators.min(0)]],
    seuilAlerte: [5, [Validators.min(0)]],
    categorieId: [0, Validators.min(1)],
  });

  ngOnInit(): void {
    this.categorieService.getAll().subscribe(c => this.categories.set(c));

    const param = this.route.snapshot.paramMap.get('id');
    if (param) {
      this.id = +param;
      this.form.controls.reference.disable(); // la référence ne change pas
      this.form.controls.quantite.disable(); // le stock change via les mouvements
      this.produitService.getById(this.id).subscribe({
        next: p => this.form.patchValue({ ...p, categorieId: p.categorie.id }),
        error: err => this.erreurServeur.set(err.error?.message ?? 'Produit introuvable'),
      });
    }
  }

  enregistrer(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const v = this.form.getRawValue(); // getRawValue inclut les champs désactivés
    const produit: Produit = {
      reference: v.reference,
      nom: v.nom,
      taille: v.taille as Produit['taille'],
      couleur: v.couleur,
      prixAchat: v.prixAchat,
      prixVente: v.prixVente,
      quantite: v.quantite,
      seuilAlerte: v.seuilAlerte,
      categorie: { id: v.categorieId, nom: '' },
    };

    const requete = this.id
      ? this.produitService.update(this.id, produit)
      : this.produitService.create(produit);

    requete.subscribe({
      next: () => this.router.navigate(['/produits']),
      error: err => this.erreurServeur.set(err.error?.message ?? 'Erreur inconnue'),
    });
  }
}

import { Routes } from '@angular/router';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { ProduitListComponent } from './pages/produit-list/produit-list.component';
import { ProduitFormComponent } from './pages/produit-form/produit-form.component';
import { MouvementsComponent } from './pages/mouvements/mouvements.component';
import { CategoriesComponent } from './pages/categories/categories.component';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: DashboardComponent, title: 'Tableau de bord' },
  { path: 'produits', component: ProduitListComponent, title: 'Produits' },
  { path: 'produits/nouveau', component: ProduitFormComponent, title: 'Nouveau produit' },
  { path: 'produits/:id/modifier', component: ProduitFormComponent, title: 'Modifier' },
  { path: 'categories', component: CategoriesComponent, title: 'Catégories' },
  { path: 'mouvements', component: MouvementsComponent, title: 'Mouvements' },
  { path: '**', redirectTo: 'dashboard' },
];

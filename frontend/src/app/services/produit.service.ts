import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../api.config';
import { Produit } from '../models/models';

export interface FiltresProduit {
  q?: string;
  taille?: string;
  categorieId?: number;
}

@Injectable({ providedIn: 'root' })
export class ProduitService {
  private http = inject(HttpClient);
  private url = `${API_URL}/produits`;

  getAll(filtres: FiltresProduit = {}): Observable<Produit[]> {
    let params = new HttpParams();
    if (filtres.q) params = params.set('q', filtres.q);
    if (filtres.taille) params = params.set('taille', filtres.taille);
    if (filtres.categorieId) params = params.set('categorieId', filtres.categorieId);
    return this.http.get<Produit[]>(this.url, { params });
  }

  getById(id: number): Observable<Produit> {
    return this.http.get<Produit>(`${this.url}/${id}`);
  }

  create(p: Produit): Observable<Produit> {
    return this.http.post<Produit>(this.url, p);
  }

  update(id: number, p: Produit): Observable<Produit> {
    return this.http.put<Produit>(`${this.url}/${id}`, p);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}

import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../api.config';
import { Dashboard, MouvementRequest, MouvementStock } from '../models/models';

@Injectable({ providedIn: 'root' })
export class MouvementService {
  private http = inject(HttpClient);

  enregistrer(req: MouvementRequest): Observable<MouvementStock> {
    return this.http.post<MouvementStock>(`${API_URL}/mouvements`, req);
  }

  historique(produitId?: number): Observable<MouvementStock[]> {
    const q = produitId ? `?produitId=${produitId}` : '';
    return this.http.get<MouvementStock[]>(`${API_URL}/mouvements${q}`);
  }

  dashboard(): Observable<Dashboard> {
    return this.http.get<Dashboard>(`${API_URL}/dashboard`);
  }
}

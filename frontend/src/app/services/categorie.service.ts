import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../api.config';
import { Categorie } from '../models/models';

@Injectable({ providedIn: 'root' })
export class CategorieService {
  private http = inject(HttpClient);
  private url = `${API_URL}/categories`;

  getAll(): Observable<Categorie[]> {
    return this.http.get<Categorie[]>(this.url);
  }

  create(c: Categorie): Observable<Categorie> {
    return this.http.post<Categorie>(this.url, c);
  }

  update(id: number, c: Categorie): Observable<Categorie> {
    return this.http.put<Categorie>(`${this.url}/${id}`, c);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}

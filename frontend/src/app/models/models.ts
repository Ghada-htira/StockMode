// Interfaces TypeScript = "contrat" des objets JSON échangés avec l'API.
export type Taille = 'XS' | 'S' | 'M' | 'L' | 'XL' | 'XXL';
export type TypeMouvement = 'ENTREE' | 'SORTIE';

export interface Categorie {
  id?: number;
  nom: string;
  description?: string;
}

export interface Produit {
  id?: number;
  reference: string;
  nom: string;
  taille: Taille;
  couleur: string;
  prixAchat: number;
  prixVente: number;
  quantite: number;
  seuilAlerte: number;
  categorie: Categorie;
  enAlerte?: boolean;
}

export interface MouvementStock {
  id: number;
  produit: Produit;
  type: TypeMouvement;
  quantite: number;
  motif?: string;
  dateMouvement: string;
}

export interface MouvementRequest {
  produitId: number;
  type: TypeMouvement;
  quantite: number;
  motif?: string;
}

export interface Dashboard {
  nbProduits: number;
  nbCategories: number;
  totalPieces: number;
  valeurStock: number;
  alertes: Produit[];
}

package com.pwa.stock.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * Un Produit represente une declinaison vendable d'un article :
 * un modele + une taille + une couleur, avec son propre stock.
 */
@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 30)
    @Column(nullable = false, unique = true)
    private String reference;

    @NotBlank @Size(max = 120)
    private String nom;

    @NotNull
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR) // colonne VARCHAR (evite l'attente d'un type ENUM MySQL en validate)
    private Taille taille;

    @NotBlank
    private String couleur;

    @NotNull @PositiveOrZero
    private BigDecimal prixAchat;

    @NotNull @Positive
    private BigDecimal prixVente;

    @Min(0)
    private int quantite;

    @Min(0)
    private int seuilAlerte = 5;

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    /** Propriete calculee (non stockee) exposee dans le JSON : "enAlerte". */
    @Transient
    public boolean isEnAlerte() {
        return quantite <= seuilAlerte;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Taille getTaille() { return taille; }
    public void setTaille(Taille taille) { this.taille = taille; }
    public String getCouleur() { return couleur; }
    public void setCouleur(String couleur) { this.couleur = couleur; }
    public BigDecimal getPrixAchat() { return prixAchat; }
    public void setPrixAchat(BigDecimal prixAchat) { this.prixAchat = prixAchat; }
    public BigDecimal getPrixVente() { return prixVente; }
    public void setPrixVente(BigDecimal prixVente) { this.prixVente = prixVente; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public int getSeuilAlerte() { return seuilAlerte; }
    public void setSeuilAlerte(int seuilAlerte) { this.seuilAlerte = seuilAlerte; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
}

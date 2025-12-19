package com.exemple.grcp.entities;

import jakarta.persistence.*;

@Entity
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double solde;

    private String dateCreation;

    private String type; // This should store "COURANT" or "EPARGNE" as String

    // Constructors
    public Compte() {}

    public Compte(double solde, String dateCreation, String type) {
        this.solde = solde;
        this.dateCreation = dateCreation;
        this.type = type;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }

    public String getDateCreation() { return dateCreation; }
    public void setDateCreation(String dateCreation) { this.dateCreation = dateCreation; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
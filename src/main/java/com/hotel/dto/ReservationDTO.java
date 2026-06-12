package com.hotel.dto;

import java.time.LocalDate;

public class ReservationDTO {
    private Long id;
    private Long clientId;        // ← AJOUTER
    private String nomClient;
    private String numeroChambre;
    private String typeChambre;
    private Double prixChambre;
    private LocalDate dateArrivee;
    private LocalDate dateDepart;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClientId() { return clientId; }              // ← AJOUTER
    public void setClientId(Long clientId) { this.clientId = clientId; } // ← AJOUTER
    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }
    public String getNumeroChambre() { return numeroChambre; }
    public void setNumeroChambre(String numeroChambre) { this.numeroChambre = numeroChambre; }
    public String getTypeChambre() { return typeChambre; }
    public void setTypeChambre(String typeChambre) { this.typeChambre = typeChambre; }
    public Double getPrixChambre() { return prixChambre; }
    public void setPrixChambre(Double prixChambre) { this.prixChambre = prixChambre; }
    public LocalDate getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(LocalDate dateArrivee) { this.dateArrivee = dateArrivee; }
    public LocalDate getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDate dateDepart) { this.dateDepart = dateDepart; }
}
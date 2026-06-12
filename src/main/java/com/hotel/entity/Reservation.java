package com.hotel.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateArrivee;
    private LocalDate dateDepart;

    @ManyToOne
    @JoinColumn(name = "client_id")
    @JsonIgnoreProperties("reservations")  // ← AJOUTÉ
    private Client client;

    @ManyToOne
    @JoinColumn(name = "chambre_id")
    @JsonIgnoreProperties("reservations")  // ← AJOUTÉ
    private Chambre chambre;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(LocalDate dateArrivee) { this.dateArrivee = dateArrivee; }
    public LocalDate getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDate dateDepart) { this.dateDepart = dateDepart; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Chambre getChambre() { return chambre; }
    public void setChambre(Chambre chambre) { this.chambre = chambre; }
}
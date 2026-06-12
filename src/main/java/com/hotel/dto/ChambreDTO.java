package com.hotel.dto;

public class ChambreDTO {
    private Long id;
    private String numero;
    private String type;
    private Double prix;
    private boolean libre;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getPrix() { return prix; }
    public void setPrix(Double prix) { this.prix = prix; }
    public boolean isLibre() { return libre; }
    public void setLibre(boolean libre) { this.libre = libre; }
}
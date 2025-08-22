// src/main/java/com/pharmacie/pharmacie/dto/PharmacieCreateDto.java
package com.pharmacie.pharmacie.dto;

public class PharmacieCreateDto {
    private String nom;
    private String adresse;    // ex: "Lomé, Tokoin"
    private String telephone;
    private boolean pharmacieDeGarde;
    private double latitude;   // sera calculé automatiquement
    private double longitude;  // sera calculé automatiquement

    // getters & setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public boolean isPharmacieDeGarde() { return pharmacieDeGarde; }
    public void setPharmacieDeGarde(boolean pharmacieDeGarde) { this.pharmacieDeGarde = pharmacieDeGarde; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}

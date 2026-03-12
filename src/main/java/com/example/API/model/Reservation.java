package com.example.API.model;

import java.time.LocalDate;

public class Reservation {

    private String nomClient;
    private String telephone;
    private String email;
    private int numeroChambre;
    private String descriptionChambre;
    private LocalDate dateReservation;

    // Constructeur vide
    public Reservation() {}

    // Getters et Setters
    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getNumeroChambre() { return numeroChambre; }
    public void setNumeroChambre(int numeroChambre) { this.numeroChambre = numeroChambre; }

    public String getDescriptionChambre() { return descriptionChambre; }
    public void setDescriptionChambre(String descriptionChambre) {
        this.descriptionChambre = descriptionChambre;
    }

    public LocalDate getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }
}
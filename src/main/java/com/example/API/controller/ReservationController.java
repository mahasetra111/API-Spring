package com.example.API.controller;

import com.example.API.model.Reservation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class ReservationController {

    // Stockage en mémoire vive (pas de base de données)
    private List<Reservation> reservations = new ArrayList<>();

    // ─────────────────────────────────────────
    // GET /booking → récupérer toutes les réservations
    // ─────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(reservations);
    }

    // ─────────────────────────────────────────
    // POST /booking → créer une réservation
    // ─────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> creerReservation(@RequestBody Reservation reservation) {

        // BONUS : Vérifier que le numéro de chambre est entre 1 et 9
        if (reservation.getNumeroChambre() < 1 || reservation.getNumeroChambre() > 9) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)  // 400
                    .body("Les numéros de chambres sont compris entre 1 et 9 uniquement.");
        }

        // Vérifier si la chambre est déjà réservée à cette date
        boolean dejaReservee = reservations.stream().anyMatch(r ->
                r.getNumeroChambre() == reservation.getNumeroChambre() &&
                        r.getDateReservation().equals(reservation.getDateReservation())
        );

        if (dejaReservee) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)  // 409
                    .body("La chambre " + reservation.getNumeroChambre() +
                            " n'est plus disponible pour cette date.");
        }

        // Ajouter la réservation en mémoire
        reservations.add(reservation);

        return ResponseEntity
                .status(HttpStatus.OK)  // 200
                .body(reservations);
    }
}
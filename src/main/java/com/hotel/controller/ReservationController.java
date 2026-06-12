package com.hotel.controller;

import com.hotel.dto.ReservationDTO;
import com.hotel.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/{clientId}/chambre/{chambreId}")
    public ResponseEntity<ReservationDTO> reserver(
            @PathVariable Long clientId,
            @PathVariable Long chambreId,
            @RequestParam LocalDate dateArrivee,
            @RequestParam LocalDate dateDepart) {
        return ResponseEntity.ok(
            reservationService.reserver(clientId, chambreId, dateArrivee, dateDepart));
    }

    @GetMapping
    public ResponseEntity<List<ReservationDTO>> findAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ReservationDTO>> findByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(reservationService.findByClient(clientId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
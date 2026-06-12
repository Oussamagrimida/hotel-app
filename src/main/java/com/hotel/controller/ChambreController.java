package com.hotel.controller;

import com.hotel.dto.ChambreDTO;
import com.hotel.service.ChambreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chambres")
public class ChambreController {

    @Autowired
    private ChambreService chambreService;

    @PostMapping
    public ResponseEntity<?> ajouter(@RequestBody ChambreDTO dto) {
        try {
            return ResponseEntity.ok(chambreService.save(dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of("erreur", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<ChambreDTO>> findAll() {
        return ResponseEntity.ok(chambreService.findAll());
    }

    @GetMapping("/libres")
    public ResponseEntity<List<ChambreDTO>> findLibres() {
        return ResponseEntity.ok(chambreService.findLibres());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        chambreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
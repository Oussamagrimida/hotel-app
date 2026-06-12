package com.hotel.service;

import com.hotel.dao.ChambreRepository;
import com.hotel.dao.ClientRepository;
import com.hotel.dao.ReservationRepository;
import com.hotel.dto.ReservationDTO;
import com.hotel.entity.Chambre;
import com.hotel.entity.Client;
import com.hotel.entity.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    @Autowired private ReservationRepository reservationRepository;
    @Autowired private ChambreRepository     chambreRepository;
    @Autowired private ClientRepository      clientRepository;

    @Transactional
    public ReservationDTO reserver(Long clientId, Long chambreId,
                                   LocalDate dateArrivee, LocalDate dateDepart) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        Chambre chambre = chambreRepository.findById(chambreId)
                .orElseThrow(() -> new RuntimeException("Chambre introuvable"));

        if (!chambre.isLibre()) {
            throw new RuntimeException("Chambre non disponible");
        }

        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setChambre(chambre);
        reservation.setDateArrivee(dateArrivee);
        reservation.setDateDepart(dateDepart);

        chambre.setLibre(false);
        chambreRepository.save(chambre);

        return toDTO(reservationRepository.save(reservation));
    }

    public List<ReservationDTO> findAll() {
        return reservationRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ReservationDTO> findByClient(Long clientId) {
        return reservationRepository.findByClientId(clientId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    /**
     * Annule une réservation et remet la chambre en libre.
     */
    @Transactional
    public void delete(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable"));

        // Remettre la chambre disponible
        Chambre chambre = reservation.getChambre();
        chambre.setLibre(true);
        chambreRepository.save(chambre);

        reservationRepository.deleteById(id);
    }

    private ReservationDTO toDTO(Reservation r) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(r.getId());
        dto.setClientId(r.getClient().getId());
        dto.setNomClient(r.getClient().getPrenom() + " " + r.getClient().getNom());
        dto.setNumeroChambre(r.getChambre().getNumero());
        dto.setTypeChambre(r.getChambre().getType());
        dto.setPrixChambre(r.getChambre().getPrix());
        dto.setDateArrivee(r.getDateArrivee());
        dto.setDateDepart(r.getDateDepart());
        return dto;
    }
}
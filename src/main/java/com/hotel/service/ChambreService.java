package com.hotel.service;

import com.hotel.dao.ChambreRepository;
import com.hotel.dto.ChambreDTO;
import com.hotel.entity.Chambre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChambreService {

    @Autowired
    private ChambreRepository chambreRepository;

    public Chambre save(ChambreDTO dto) {
        if (dto.getNumero() == null || dto.getNumero().isBlank()) {
            throw new IllegalArgumentException("Le numéro de chambre est obligatoire");
        }
        if (chambreRepository.existsByNumero(dto.getNumero().trim())) {
            throw new IllegalArgumentException("Une chambre avec ce numéro existe déjà");
        }
        Chambre chambre = new Chambre();
        chambre.setNumero(dto.getNumero().trim());
        chambre.setType(dto.getType());
        chambre.setPrix(dto.getPrix());
        chambre.setLibre(true);
        return chambreRepository.save(chambre);
    }

    public List<ChambreDTO> findAll() {
        return chambreRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ChambreDTO> findLibres() {
        return chambreRepository.findByLibreTrue()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public void delete(Long id) {
        chambreRepository.deleteById(id);
    }

    private ChambreDTO toDTO(Chambre c) {
        ChambreDTO dto = new ChambreDTO();
        dto.setId(c.getId());
        dto.setNumero(c.getNumero());
        dto.setType(c.getType());
        dto.setPrix(c.getPrix());
        dto.setLibre(c.isLibre());
        return dto;
    }
}
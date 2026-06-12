package com.hotel.dao;

import com.hotel.entity.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByLibreTrue();
    boolean existsByNumero(String numero);
}
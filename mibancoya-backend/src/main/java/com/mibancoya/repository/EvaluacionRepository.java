package com.mibancoya.repository;

import com.mibancoya.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {

    List<Evaluacion> findByUsuarioId(Long usuarioId);
    List<Evaluacion> findByEstado(String estado);
}

package com.mibancoya.service;

import com.mibancoya.model.Evaluacion;
import com.mibancoya.repository.EvaluacionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EvaluacionService {
    private final EvaluacionRepository evaluacionRepository;

    public List<Evaluacion> listarTodos(Long usuarioId) {
        return evaluacionRepository.findByUsuarioId(usuarioId);
    }

    public List<Evaluacion> listarEstados(String estado){ return evaluacionRepository.findByEstado(estado); }

    public Optional<Evaluacion> buscarPorId(Long id) {
        return evaluacionRepository.findById(id);
    }

    public Evaluacion guardar(Evaluacion evaluacion) {
        return evaluacionRepository.save(evaluacion);
    }

    public void eliminar(Long id) {
        evaluacionRepository.deleteById(id);
    }
}

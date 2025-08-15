package com.mibancoya.controller;

import org.springframework.web.bind.annotation.*;
import com.mibancoya.model.Evaluacion;
import com.mibancoya.service.EvaluacionService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {
    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping
    public List<Evaluacion> listarEvaluaciones(Long usuarioId) {
        return evaluacionService.listarTodos(usuarioId);
    }

    @PostMapping
    public Evaluacion crearEvaluacion(@RequestBody Evaluacion evaluacion) {
        return evaluacionService.guardar(evaluacion);
    }

    @GetMapping("/{id}")
    public Optional<Evaluacion> obtenerEvaluacion(@PathVariable Long id) {
        return evaluacionService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarEvaluacion(@PathVariable Long id) {
        evaluacionService.eliminar(id);
    }
}

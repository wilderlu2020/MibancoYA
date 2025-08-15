package com.mibancoya.controller;

import com.mibancoya.model.Credito;
import com.mibancoya.service.CreditoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/creditos")
@RequiredArgsConstructor
public class CreditoController {
    private final CreditoService creditoService;


    @GetMapping
    public List<Credito> listarCreditos(Long usuarioId) {
        return creditoService.listarTodos(usuarioId);
    }

    @PostMapping
    public Credito crearCredito(@RequestBody Credito credito) {
        return creditoService.guardar(credito);
    }

    @GetMapping("/{id}")
    public Optional<Credito> obtenerCredito(@PathVariable Long id) {
        return creditoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarCredito(@PathVariable Long id) {
        creditoService.eliminar(id);
    }
}

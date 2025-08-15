package com.mibancoya.controller;

import com.mibancoya.model.Ahorro;
import com.mibancoya.service.AhorroService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ahorros")
@AllArgsConstructor
public class AhorroController {
    private final AhorroService ahorroService;

    @GetMapping
    public List<Ahorro> listar(@RequestParam(required = false) Long usuarioId,
                               @RequestParam(required = false) Long metaId) {
        if (usuarioId != null && metaId != null) {
            return ahorroService.listarPorUsuarioYMeta(usuarioId, metaId);
        } else if (usuarioId != null) {
            return ahorroService.listarPorUsuario(usuarioId);
        } else if (metaId != null) {
            return ahorroService.listarPorMeta(metaId);
        } else {
            // retornar todos (podrías implementar paging en el futuro)
            return List.of(); // devolver lista vacía en lugar de comportamiento inseguro
        }
    }
}
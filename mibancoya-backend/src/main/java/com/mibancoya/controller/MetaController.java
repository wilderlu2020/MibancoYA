package com.mibancoya.controller;

import com.mibancoya.dto.AhorroDTO;
import com.mibancoya.dto.MetaAhorroDTO;
import com.mibancoya.model.Ahorro;
import com.mibancoya.model.MetaAhorro;
import com.mibancoya.service.MetaAhorroService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/metas")
public class MetaController {
    private final MetaAhorroService service;
    private final ModelMapper mapper;

    public MetaController(MetaAhorroService service, ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<MetaAhorroDTO> crearMeta(@PathVariable Long usuarioId,
                                                   @Valid @RequestBody MetaAhorroDTO dto) {
        MetaAhorro meta = mapper.map(dto, MetaAhorro.class);
        MetaAhorro creado = service.crearMeta(meta, usuarioId);
        return ResponseEntity.ok(mapper.map(creado, MetaAhorroDTO.class));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<MetaAhorroDTO>> listar(@PathVariable Long usuarioId) {
        List<MetaAhorroDTO> list = service.listarPorUsuario(usuarioId)
                .stream().map(m -> mapper.map(m, MetaAhorroDTO.class)).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PostMapping("/{metaId}/aportes")
    public ResponseEntity<AhorroDTO> agregarAporte(@PathVariable Long metaId,
                                                   @Valid @RequestBody AhorroDTO dto) {
        Ahorro aporte = mapper.map(dto, Ahorro.class);
        Ahorro saved = service.agregarAporte(metaId, aporte);
        return ResponseEntity.ok(mapper.map(saved, AhorroDTO.class));
    }
}

package com.mibancoya.service;

import com.mibancoya.model.*;
import com.mibancoya.repository.*;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class MetaAhorroService {
    private final MetaAhorroRepository metaAhorroRepository;
    private final UsuarioRepository usuarioRepository;
    private final AhorroRepository ahorroRepository;
    private final CreditoRepository creditoRepository;
    private final ModelMapper mapper;


    public MetaAhorro crearMeta(MetaAhorro meta, Long usuarioId) {
        Usuario u = usuarioRepository.findById(usuarioId).orElseThrow();
        meta.setUsuario(u);
        meta.setMontoActual(BigDecimal.ZERO);
        return metaAhorroRepository.save(meta);
    }

    public List<MetaAhorro> listarPorUsuario(Long usuarioId){
        return metaAhorroRepository.findByUsuarioId(usuarioId);
    }

    @Transactional
    public Ahorro agregarAporte(Long metaId, Ahorro aporte) {
        MetaAhorro meta = metaAhorroRepository.findById(metaId).orElseThrow();
        aporte.setFecha(OffsetDateTime.now());
        aporte.setMeta(meta);
        aporte.setUsuario(meta.getUsuario());
        Ahorro saved = ahorroRepository.save(aporte);

        BigDecimal nuevo = meta.getMontoActual().add(aporte.getMonto());
        meta.setMontoActual(nuevo);
        if (nuevo.compareTo(meta.getMontoObjetivo()) >= 0) {
            meta.setEstado(MetaAhorro.EstadoMeta.CUMPLIDA);
            // crear crédito disponible automático (ejemplo simple)
            Credito credito = Credito.builder()
                    .usuario(meta.getUsuario())
                    .meta(meta)
                    .monto(meta.getMontoObjetivo().multiply(new BigDecimal("0.5"))) // ejemplo: 50% del objetivo
                    .interes(new BigDecimal("0.02"))
                    .plazoMeses(6)
                    .estado(Credito.EstadoCredito.DISPONIBLE)
                    .build();
            creditoRepository.save(credito);
        }
        metaAhorroRepository.save(meta);
        return saved;
    }
}

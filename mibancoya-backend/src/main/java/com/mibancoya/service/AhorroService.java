package com.mibancoya.service;

import com.mibancoya.model.Ahorro;
import com.mibancoya.repository.AhorroRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class AhorroService {
    private final AhorroRepository ahorroRepository;

    public List<Ahorro> listarPorUsuario(Long usuarioId) {
        return ahorroRepository.findByUsuarioId(usuarioId);
    }

    public List<Ahorro> listarPorMeta(Long metaId) {
        return ahorroRepository.findByMetaId(metaId);
    }

    public List<Ahorro> listarPorUsuarioYMeta(Long usuarioId, Long metaId) {
        return ahorroRepository.findByUsuarioIdAndMetaId(usuarioId, metaId);
    }

    public Ahorro obtenerPorId(Long id) {
        return ahorroRepository.findById(id).orElseThrow(() -> new RuntimeException("Ahorro no encontrado con id: " + id));
    }

    public Ahorro guardar(Ahorro ahorro) {
        return ahorroRepository.save(ahorro);
    }

    public void eliminar(Long id) {
        ahorroRepository.deleteById(id);
    }
}

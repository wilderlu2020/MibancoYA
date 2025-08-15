package com.mibancoya.service;

import com.mibancoya.model.Credito;
import com.mibancoya.repository.CreditoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CreditoService {
    private final CreditoRepository creditoRepository;

    public List<Credito> listarTodos(Long usuarioId) {
        return creditoRepository.findByUsuarioId(usuarioId);
    }

    public Optional<Credito> buscarPorId(Long id) {
        return creditoRepository.findById(id);
    }

    public Credito guardar(Credito credito) {
        return creditoRepository.save(credito);
    }

    public void eliminar(Long id) {
        creditoRepository.deleteById(id);
    }
}

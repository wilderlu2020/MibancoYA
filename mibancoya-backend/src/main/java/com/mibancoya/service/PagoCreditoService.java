package com.mibancoya.service;

import com.mibancoya.model.PagoCredito;
import com.mibancoya.repository.PagoCreditoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PagoCreditoService {
    private final PagoCreditoRepository pagoCreditoRepository;

    public List<PagoCredito> listarTodos(Long usuarioId) {
        return pagoCreditoRepository.findByUsuarioId(usuarioId);
    }

    public Optional<PagoCredito> buscarPorId(Long creditoId) {
        return pagoCreditoRepository.findByCreditoId(creditoId);
    }

    public PagoCredito guardar(PagoCredito pagoCredito) {
        return pagoCreditoRepository.save(pagoCredito);
    }

    public void eliminar(Long id) {
        pagoCreditoRepository.deleteById(id);
    }
}

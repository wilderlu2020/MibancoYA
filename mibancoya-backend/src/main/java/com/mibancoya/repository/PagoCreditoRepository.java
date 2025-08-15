package com.mibancoya.repository;

import com.mibancoya.model.PagoCredito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PagoCreditoRepository extends JpaRepository<PagoCredito, Long> {
    // Buscar pagos por el ID del crédito
    Optional<PagoCredito> findByCreditoId(Long creditoId);

    // Buscar pagos por el ID del cliente
    List<PagoCredito> findByUsuarioId(Long usuarioId);
}

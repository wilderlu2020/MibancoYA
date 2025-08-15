package com.mibancoya.repository;

import com.mibancoya.model.Ahorro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AhorroRepository  extends JpaRepository<Ahorro, Long> {
    List<Ahorro> findByMetaId(Long metaId);
    List<Ahorro> findByUsuarioId(Long usuarioId);
    List<Ahorro> findByUsuarioIdAndMetaId(Long usuarioId, Long metaId);
}

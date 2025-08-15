package com.mibancoya.service;

import com.mibancoya.dto.UsuarioDTO;
import com.mibancoya.model.Usuario;
import com.mibancoya.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@AllArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final ModelMapper mapper;


    public UsuarioDTO crearUsuario(UsuarioDTO dto) {
        Usuario u = mapper.map(dto, Usuario.class);
        u.setPasswordHash(dto.getPassword()); // EN PRODUCCIÓN: hashear con BCrypt
        u.setFechaRegistro(OffsetDateTime.now());
        Usuario saved = usuarioRepository.save(u);
        return mapper.map(saved, UsuarioDTO.class);
    }

    public UsuarioDTO obtenerPorId(Long id) {
        Usuario u = usuarioRepository.findById(id).orElseThrow();
        return mapper.map(u, UsuarioDTO.class);
    }
}

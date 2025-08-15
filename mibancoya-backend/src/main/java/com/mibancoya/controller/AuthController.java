package com.mibancoya.controller;

import com.mibancoya.dto.*;
import com.mibancoya.model.Usuario;
import com.mibancoya.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.mibancoya.security.JwtUtil;


import java.time.OffsetDateTime;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (usuarioRepository.existsByCorreo(req.getCorreo())) {
            return ResponseEntity.badRequest().body("Correo ya registrado");
        }
        if (usuarioRepository.existByCedula(req.getCedula())) {
            return ResponseEntity.badRequest().body("Cédula ya registrada");
        }

        Usuario u = Usuario.builder()
                .nombre(req.getNombre())
                .correo(req.getCorreo())
                .cedula(req.getCedula())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .fechaRegistro(OffsetDateTime.now())
                .roles(Set.of("USER"))
                .build();
        Usuario saved = usuarioRepository.save(u);
        String token = jwtUtil.generateToken(saved.getCorreo());
        return ResponseEntity.ok(new AuthResponse(token, saved.getCorreo(), saved.getId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getCorreo(), req.getPassword()));
            // si llegó hasta aquí, autenticación ok
            String token = jwtUtil.generateToken(req.getCorreo());
            Usuario u = usuarioRepository.findByCorreo(req.getCorreo()).orElseThrow();
            return ResponseEntity.ok(new AuthResponse(token, u.getCorreo(), u.getId()));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }
}

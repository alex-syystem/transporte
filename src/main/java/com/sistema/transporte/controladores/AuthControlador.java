package com.sistema.transporte.controladores;

import com.sistema.transporte.dto.LoginRequest;
import com.sistema.transporte.entidades.Usuario;
import com.sistema.transporte.repositorios.UsuarioRepositorio;
import com.sistema.transporte.seguridad.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Autenticación", description = "Operaciones de login")
@RestController
@RequestMapping("/auth")
public class AuthControlador {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Iniciar sesión")
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {

        Usuario usuario = usuarioRepositorio.findById(request.getCedula())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtUtil.generarToken(usuario.getCedula());

        return Map.of(
                "token", token,
                "cedula", usuario.getCedula(),
                "rol", usuario.getRol().name()
        );
    }
}
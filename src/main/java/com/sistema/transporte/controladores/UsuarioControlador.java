package com.sistema.transporte.controladores;

import com.sistema.transporte.entidades.Usuario;
import com.sistema.transporte.servicios.UsuarioServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

import java.util.List;

@Tag(name = "Usuarios", description = "Operaciones relacionadas con usuarios")
@RestController
@RequestMapping("/usuarios")
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Operation(summary = "Crear usuario")
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioServicio.crearUsuario(usuario);
    }

    @Operation(summary = "Listar usuarios")
    @GetMapping
    public List<Map<String, Object>> listarUsuarios() {
        return usuarioServicio.listarUsuarios();
    }

    @Operation(summary = "Buscar por cédula")
    @GetMapping("/{cedula}")
    public Map<String, Object> obtenerPorCedula(@PathVariable String cedula) {
    return usuarioServicio.obtenerUsuarioResumenPorCedula(cedula);
}

    @Operation(summary = "Inactivar usuario")
    @DeleteMapping("/{cedula}")
    public String inactivarUsuario(@PathVariable String cedula) {
        usuarioServicio.inactivarUsuario(cedula);
        return "Usuario eliminado correctamente";
    }

    @Operation(summary = "Actualizar usuario")
    @PutMapping("/{cedula}")
    public Map<String, Object> actualizarUsuario(@PathVariable String cedula, @RequestBody Usuario usuario) {
    return usuarioServicio.actualizarUsuario(cedula, usuario);
    }

    
}
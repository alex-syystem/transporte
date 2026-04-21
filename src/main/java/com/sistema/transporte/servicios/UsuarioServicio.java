package com.sistema.transporte.servicios;

import com.sistema.transporte.entidades.Tarjeta;
import com.sistema.transporte.entidades.Usuario;
import com.sistema.transporte.enums.*;
import com.sistema.transporte.enums.EstadoUsuario;
import com.sistema.transporte.repositorios.TarjetaRepositorio;
import com.sistema.transporte.repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private TarjetaRepositorio tarjetaRepositorio;

    @Transactional
    public Usuario crearUsuario(Usuario usuario) {

        if (usuarioRepositorio.existsById(usuario.getCedula())) {
            throw new RuntimeException("Ya existe un usuario con esa cédula");
        }

        if (usuario.getCedula() == null || usuario.getCedula().isBlank()) {
            throw new RuntimeException("La cédula es obligatoria");
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new RuntimeException("La contraseña es obligatoria");
        }

        usuario.setEstado(EstadoUsuario.ACTIVO);
        usuario.setFechaRegistro(LocalDateTime.now());

        Usuario usuarioGuardado = usuarioRepositorio.save(usuario);

        Tarjeta tarjeta = new Tarjeta();
        tarjeta.setNumeroTarjeta(generarNumeroTarjeta());
        tarjeta.setSaldo(BigDecimal.ZERO);
        tarjeta.setTipoTarjeta(usuario.getTipoTarjeta());
        tarjeta.setEstado(EstadoTarjeta.ACTIVA);
        tarjeta.setCreditoUsado(false);
        tarjeta.setFechaCreacion(LocalDateTime.now());
        tarjeta.setUsuario(usuarioGuardado);

        tarjetaRepositorio.save(tarjeta);

        return usuarioGuardado;
    }

    public List<Map<String, Object>> listarUsuarios() {
        return usuarioRepositorio.findAll().stream()
                .filter(usuario -> usuario.getEstado() == EstadoUsuario.ACTIVO)
                .map(this::construirResumenUsuario)
                .toList();
    }

    public Usuario obtenerPorCedula(String cedula) {
        return usuarioRepositorio.findById(cedula)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Map<String, Object> obtenerUsuarioResumenPorCedula(String cedula) {
        Usuario usuario = obtenerPorCedula(cedula);
        return construirResumenUsuario(usuario);
    }

    @Transactional
    public void inactivarUsuario(String cedula) {
        Usuario usuario = obtenerPorCedula(cedula);

        usuario.setEstado(EstadoUsuario.INACTIVO);
        usuarioRepositorio.save(usuario);

        usuario.getTarjetas().forEach(tarjeta -> {
            tarjeta.setEstado(EstadoTarjeta.BLOQUEADA);
            tarjetaRepositorio.save(tarjeta);
        });
    }

    private String generarNumeroTarjeta() {
        return String.valueOf(System.currentTimeMillis());
    }

    @Transactional
    public Map<String, Object> actualizarUsuario(String cedula, Usuario datosActualizados) {
        Usuario usuarioExistente = obtenerPorCedula(cedula);

        if (datosActualizados.getNombre() != null && !datosActualizados.getNombre().isBlank()) {
            usuarioExistente.setNombre(datosActualizados.getNombre());
        }

        if (datosActualizados.getPassword() != null && !datosActualizados.getPassword().isBlank()) {
            usuarioExistente.setPassword(datosActualizados.getPassword());
        }

        if (datosActualizados.getRol() != null) {
            usuarioExistente.setRol(datosActualizados.getRol());
        }

        if (datosActualizados.getTipoTarjeta() != null) {
            usuarioExistente.setTipoTarjeta(datosActualizados.getTipoTarjeta());
        }

        Usuario usuarioActualizado = usuarioRepositorio.save(usuarioExistente);
        return construirResumenUsuario(usuarioActualizado);
    }

    private Map<String, Object> construirResumenUsuario(Usuario usuario) {
        Map<String, Object> map = new HashMap<>();
        map.put("cedula", usuario.getCedula());
        map.put("nombre", usuario.getNombre());
        map.put("estado", usuario.getEstado());
        map.put("rol", usuario.getRol());
        map.put("tipoTarjeta", usuario.getTipoTarjeta());

        if (usuario.getTarjetas() != null && !usuario.getTarjetas().isEmpty()) {
            map.put("numeroTarjeta", usuario.getTarjetas().get(0).getNumeroTarjeta());
        } else {
            map.put("numeroTarjeta", null);
        }

        return map;
    }
}
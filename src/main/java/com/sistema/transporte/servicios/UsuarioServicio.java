package com.sistema.transporte.servicios;

import com.sistema.transporte.entidades.Tarjeta;
import com.sistema.transporte.entidades.Usuario;
import com.sistema.transporte.enums.EstadoTarjeta;
import com.sistema.transporte.enums.EstadoUsuario;
import com.sistema.transporte.repositorios.TarjetaRepositorio;
import com.sistema.transporte.repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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

    public List<Usuario> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public Usuario obtenerPorCedula(String cedula) {
        return usuarioRepositorio.findById(cedula)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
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
}

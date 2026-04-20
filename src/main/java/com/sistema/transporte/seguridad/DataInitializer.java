package com.sistema.transporte.seguridad;

import com.sistema.transporte.entidades.Tarifa;
import com.sistema.transporte.entidades.Usuario;
import com.sistema.transporte.enums.Rol;
import com.sistema.transporte.enums.TipoTarjeta;
import com.sistema.transporte.repositorios.TarifaRepositorio;
import com.sistema.transporte.repositorios.UsuarioRepositorio;
import com.sistema.transporte.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private TarifaRepositorio tarifaRepositorio;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        inicializarTarifas();
        inicializarAdmins();
    }

    private void inicializarTarifas() {
        if (tarifaRepositorio.count() == 0) {

            Tarifa normal = new Tarifa();
            normal.setTipoTarjeta(TipoTarjeta.NORMAL);
            normal.setMonto(new BigDecimal("0.30"));

            Tarifa estudiante = new Tarifa();
            estudiante.setTipoTarjeta(TipoTarjeta.ESTUDIANTE);
            estudiante.setMonto(new BigDecimal("0.15"));

            Tarifa adulto = new Tarifa();
            adulto.setTipoTarjeta(TipoTarjeta.ADULTO);
            adulto.setMonto(new BigDecimal("0.15"));

            tarifaRepositorio.save(normal);
            tarifaRepositorio.save(estudiante);
            tarifaRepositorio.save(adulto);

            System.out.println("✅ Tarifas iniciales creadas");
        } else {
            System.out.println("ℹ️ Las tarifas ya existen");
        }
    }

    private void inicializarAdmins() {
        crearAdminSiNoExiste("0101010101", "alex", "alex123");
        crearAdminSiNoExiste("0202020202", "andres", "andres123");
        crearAdminSiNoExiste("0303030303", "gustavo", "gustavo123");
        crearAdminSiNoExiste("0404040404", "jordy", "jordy123");
    }

    private void crearAdminSiNoExiste(String cedula, String nombre, String password) {
        if (!usuarioRepositorio.existsById(cedula)) {

            Usuario admin = new Usuario();
            admin.setCedula(cedula);
            admin.setNombre(nombre);
            admin.setPassword(passwordEncoder.encode(password));
            admin.setRol(Rol.ADMIN);
            admin.setTipoTarjeta(TipoTarjeta.NORMAL);

            usuarioServicio.crearUsuario(admin);

            System.out.println("✅ Admin creado: " + nombre);
        } else {
            System.out.println("ℹ️ El admin ya existe: " + nombre);
        }
    }
}
package com.sistema.transporte.controladores;

import com.sistema.transporte.entidades.Recarga;
import com.sistema.transporte.servicios.RecargaServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Recargas", description = "Operaciones relacionadas con recargas")
@RestController
@RequestMapping("/recargas")
public class RecargaControlador {

    @Autowired
    private RecargaServicio recargaServicio;

    @Operation(summary = "Realizar recarga")
    @PostMapping
    public Recarga realizarRecarga(@RequestBody Recarga recarga) {
        return recargaServicio.realizarRecarga(recarga);
    }

    @Operation(summary = "Obtener recargas por número de tarjeta")
    @GetMapping("/tarjeta/{numeroTarjeta}")
    public List<Recarga> obtenerRecargasPorNumeroTarjeta(@PathVariable String numeroTarjeta) {
        return recargaServicio.obtenerRecargasPorNumeroTarjeta(numeroTarjeta);
    }
}
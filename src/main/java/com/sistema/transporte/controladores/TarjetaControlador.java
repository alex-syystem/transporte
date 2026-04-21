package com.sistema.transporte.controladores;

import com.sistema.transporte.entidades.Tarjeta;
import com.sistema.transporte.servicios.TarjetaServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Tag(name = "Tarjetas", description = "Operaciones relacionadas con tarjetas")
@RestController
@RequestMapping("/tarjetas")
public class TarjetaControlador {

    @Autowired
    private TarjetaServicio tarjetaServicio;

    @Operation(summary = "Obtener tarjeta por número")
    @GetMapping("/{numeroTarjeta}")
    public Tarjeta obtenerPorNumeroTarjeta(@PathVariable String numeroTarjeta) {
        return tarjetaServicio.obtenerPorNumeroTarjeta(numeroTarjeta);
    }

    @Operation(summary = "Consultar saldo")
    @GetMapping("/saldo/{numeroTarjeta}")
    public BigDecimal consultarSaldo(@PathVariable String numeroTarjeta) {
        return tarjetaServicio.consultarSaldo(numeroTarjeta);
    }

    @Operation(summary = "Eliminar tarjeta")
    @PutMapping("/eliminar/{numeroTarjeta}")
    public String bloquearTarjeta(@PathVariable String numeroTarjeta) {
        tarjetaServicio.bloquearTarjeta(numeroTarjeta);
        return "Tarjeta eliminada correctamente";
    }
}



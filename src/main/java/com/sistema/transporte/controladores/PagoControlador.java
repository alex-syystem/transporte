package com.sistema.transporte.controladores;

import com.sistema.transporte.entidades.Pago;
import com.sistema.transporte.servicios.PagoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Pagos", description = "Operaciones relacionadas con pagos")
@RestController
@RequestMapping("/pagos")
public class PagoControlador {

    @Autowired
    private PagoServicio pagoServicio;

    @Operation(summary = "Realizar pago")
    @PostMapping
    public Pago realizarPago( @RequestBody Pago pago) {
        return pagoServicio.realizarPago(pago);
    }

    @Operation(summary = "Obtener pagos por número de tarjeta")
    @GetMapping("/tarjeta/{numeroTarjeta}")
    public List<Pago> obtenerPagosPorNumeroTarjeta(@PathVariable String numeroTarjeta) {
        return pagoServicio.obtenerPagosPorNumeroTarjeta(numeroTarjeta);
    }
}

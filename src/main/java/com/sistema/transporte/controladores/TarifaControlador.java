package com.sistema.transporte.controladores;

import com.sistema.transporte.entidades.Tarifa;
import com.sistema.transporte.enums.TipoTarjeta;
import com.sistema.transporte.servicios.TarifaServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Tarifas", description = "Operaciones relacionadas con tarifas")
@RestController
@RequestMapping("/tarifas")
public class TarifaControlador {

    @Autowired
    private TarifaServicio tarifaServicio;

    @Operation(summary = "Listar tarifas")
    @GetMapping
    public List<Tarifa> listarTarifas() {
        return tarifaServicio.listarTarifas();
    }

    @Operation(summary = "Obtener tarifa por tipo de tarjeta")
    @GetMapping("/{tipoTarjeta}")
    public Tarifa obtenerPorTipoTarjeta(@PathVariable TipoTarjeta tipoTarjeta) {
        return tarifaServicio.obtenerPorTipoTarjeta(tipoTarjeta);
    }
}

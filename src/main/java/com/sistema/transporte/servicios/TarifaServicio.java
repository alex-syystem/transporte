package com.sistema.transporte.servicios;

import com.sistema.transporte.entidades.Tarifa;
import com.sistema.transporte.enums.TipoTarjeta;
import com.sistema.transporte.repositorios.TarifaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarifaServicio {

    @Autowired
    private TarifaRepositorio tarifaRepositorio;

    public List<Tarifa> listarTarifas() {
        return tarifaRepositorio.findAll();
    }

    public Tarifa obtenerPorTipoTarjeta(TipoTarjeta tipoTarjeta) {

        if (tipoTarjeta == null) {
            throw new RuntimeException("El tipo de tarjeta es obligatorio");
        }

        return tarifaRepositorio.findByTipoTarjeta(tipoTarjeta)
                .orElseThrow(() -> new RuntimeException("Tarifa no encontrada"));
    }
}
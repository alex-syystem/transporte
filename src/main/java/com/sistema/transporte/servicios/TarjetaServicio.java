package com.sistema.transporte.servicios;

import com.sistema.transporte.entidades.Tarjeta;
import com.sistema.transporte.enums.EstadoTarjeta;
import com.sistema.transporte.repositorios.TarjetaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TarjetaServicio {

    @Autowired
    private TarjetaRepositorio tarjetaRepositorio;

    public Tarjeta obtenerPorNumeroTarjeta(String numeroTarjeta) {

        if (numeroTarjeta == null || numeroTarjeta.isBlank()) {
            throw new RuntimeException("El número de tarjeta es obligatorio");
        }

        return tarjetaRepositorio.findByNumeroTarjeta(numeroTarjeta)
                .orElseThrow(() -> new RuntimeException("Tarjeta no encontrada"));
    }

    public BigDecimal consultarSaldo(String numeroTarjeta) {
        Tarjeta tarjeta = obtenerPorNumeroTarjeta(numeroTarjeta);
        return tarjeta.getSaldo();
    }

    @Transactional
    public void bloquearTarjeta(String numeroTarjeta) {
        Tarjeta tarjeta = obtenerPorNumeroTarjeta(numeroTarjeta);
        tarjeta.setEstado(EstadoTarjeta.BLOQUEADA);
        tarjetaRepositorio.save(tarjeta);
    }
}
package com.sistema.transporte.servicios;

import com.sistema.transporte.entidades.Pago;
import com.sistema.transporte.entidades.Tarifa;
import com.sistema.transporte.entidades.Tarjeta;
import com.sistema.transporte.repositorios.PagoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoServicio {

    @Autowired
    private PagoRepositorio pagoRepositorio;

    @Autowired
    private TarjetaServicio tarjetaServicio;

    @Autowired
    private TarifaServicio tarifaServicio;

    @Transactional
    public Pago realizarPago(Pago pago) {

        if (pago == null) {
            throw new RuntimeException("El pago es obligatorio");
        }

        if (pago.getTarjeta() == null || pago.getTarjeta().getNumeroTarjeta() == null) {
            throw new RuntimeException("El número de tarjeta es obligatorio");
        }

        Tarjeta tarjeta = tarjetaServicio.obtenerPorNumeroTarjeta(
                pago.getTarjeta().getNumeroTarjeta()
        );

        Tarifa tarifa = tarifaServicio.obtenerPorTipoTarjeta(tarjeta.getTipoTarjeta());

        BigDecimal saldoAnterior = tarjeta.getSaldo();
        BigDecimal montoPagado = tarifa.getMonto();
        BigDecimal saldoNuevo = saldoAnterior.subtract(montoPagado);

        tarjeta.setSaldo(saldoNuevo);

        pago.setTarjeta(tarjeta);
        pago.setTarifa(tarifa);
        pago.setFecha(LocalDateTime.now());
        pago.setMontoPagado(montoPagado);
        pago.setSaldoAnterior(saldoAnterior);
        pago.setSaldoNuevo(saldoNuevo);
        pago.setUsoCredito(false);

        return pagoRepositorio.save(pago);
    }

    public List<Pago> obtenerPagosPorNumeroTarjeta(String numeroTarjeta) {
        return pagoRepositorio.findByTarjetaNumeroTarjeta(numeroTarjeta);
    }
}
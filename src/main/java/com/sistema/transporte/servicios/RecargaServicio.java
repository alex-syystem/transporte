package com.sistema.transporte.servicios;

import com.sistema.transporte.entidades.Recarga;
import com.sistema.transporte.entidades.Tarjeta;
import com.sistema.transporte.repositorios.RecargaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RecargaServicio {

    @Autowired
    private RecargaRepositorio recargaRepositorio;

    @Autowired
    private TarjetaServicio tarjetaServicio;

    @Transactional
    public Recarga realizarRecarga(Recarga recarga) {

        if (recarga == null) {
            throw new RuntimeException("La recarga es obligatoria");
        }

        if (recarga.getMonto() == null || recarga.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El monto debe ser mayor a 0");
        }

        if (recarga.getTarjeta() == null || recarga.getTarjeta().getNumeroTarjeta() == null) {
            throw new RuntimeException("El número de tarjeta es obligatorio");
        }

        Tarjeta tarjeta = tarjetaServicio.obtenerPorNumeroTarjeta(
                recarga.getTarjeta().getNumeroTarjeta()
        );

        BigDecimal saldoAnterior = tarjeta.getSaldo();
        BigDecimal saldoNuevo = saldoAnterior.add(recarga.getMonto());

        tarjeta.setSaldo(saldoNuevo);

        recarga.setTarjeta(tarjeta);
        recarga.setFecha(LocalDateTime.now());
        recarga.setSaldoAnterior(saldoAnterior);
        recarga.setSaldoNuevo(saldoNuevo);

        return recargaRepositorio.save(recarga);
    }

    public List<Recarga> obtenerRecargasPorNumeroTarjeta(String numeroTarjeta) {
        return recargaRepositorio.findByTarjetaNumeroTarjeta(numeroTarjeta);
    }
}
package com.sistema.transporte.repositorios;

import com.sistema.transporte.entidades.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepositorio extends JpaRepository<Pago, Long> {

    List<Pago> findByTarjetaNumeroTarjeta(String numeroTarjeta);

}

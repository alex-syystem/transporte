package com.sistema.transporte.repositorios;

import com.sistema.transporte.entidades.Recarga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecargaRepositorio extends JpaRepository<Recarga, Long> {

    List<Recarga> findByTarjetaNumeroTarjeta(String numeroTarjeta);

}

package com.sistema.transporte.repositorios;

import com.sistema.transporte.entidades.Tarifa;
import com.sistema.transporte.enums.TipoTarjeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface TarifaRepositorio extends JpaRepository<Tarifa, Long> {
    
    Optional<Tarifa> findByTipoTarjeta(TipoTarjeta tipoTarjeta);
}

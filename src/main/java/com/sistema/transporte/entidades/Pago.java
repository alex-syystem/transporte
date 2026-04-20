package com.sistema.transporte.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Getter
@Setter
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha es obligatoria")
    @Column(nullable = false)
    private LocalDateTime fecha;

    @NotNull(message = "El monto pagado es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto pagado debe ser mayor a 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montoPagado;

    @NotNull(message = "El saldo anterior es obligatorio")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoAnterior;

    @NotNull(message = "El saldo nuevo es obligatorio")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoNuevo;

    @Column(nullable = false)
    private boolean usoCredito;

    @ManyToOne
    @JoinColumn(name = "tarjeta_id", nullable = false)
    @JsonBackReference(value = "tarjeta-pago")
    private Tarjeta tarjeta;

    @ManyToOne
    @JoinColumn(name = "tarifa_id", nullable = false)
    private Tarifa tarifa;
}
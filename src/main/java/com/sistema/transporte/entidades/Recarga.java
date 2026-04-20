package com.sistema.transporte.entidades;



import com.fasterxml.jackson.annotation.JsonBackReference;
import com.sistema.transporte.enums.MetodoPago;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "recargas")
@Getter
@Setter
public class Recarga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor a 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @NotNull(message = "La fecha es obligatoria")
    @Column(nullable = false)
    private LocalDateTime fecha;

    @NotNull(message = "El saldo anterior es obligatorio")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoAnterior;

    @NotNull(message = "El saldo nuevo es obligatorio")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoNuevo;

    @NotNull(message = "El método de pago es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MetodoPago metodoPago;

    @ManyToOne
    @JoinColumn(name = "tarjeta_id", nullable = false)
    @JsonBackReference(value = "tarjeta-recarga")
    private Tarjeta tarjeta;
}
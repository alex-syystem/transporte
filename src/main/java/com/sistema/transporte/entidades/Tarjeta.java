package com.sistema.transporte.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.sistema.transporte.enums.EstadoTarjeta;
import com.sistema.transporte.enums.TipoTarjeta;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tarjetas")
@Getter
@Setter
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El número de tarjeta es obligatorio")
    @Size(min = 5, max = 50, message = "El número de tarjeta debe tener entre 5 y 50 caracteres")
    @Column(nullable = false, unique = true, length = 50)
    private String numeroTarjeta;

    @NotNull(message = "El saldo no puede ser null")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saldo;

    @NotNull(message = "El tipo de tarjeta es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoTarjeta tipoTarjeta;

    @NotNull(message = "El estado de la tarjeta es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoTarjeta estado;

    @Column(nullable = false)
    private boolean creditoUsado;

    @NotNull(message = "La fecha de creación es obligatoria")
    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @ManyToOne
    @JoinColumn(name = "usuario_cedula", nullable = false)
    @JsonBackReference
    private Usuario usuario;

    @OneToMany(mappedBy = "tarjeta")
    @JsonManagedReference(value = "tarjeta-recarga")
    private List<Recarga> recargas = new ArrayList<>();

    @OneToMany(mappedBy = "tarjeta")
    @JsonManagedReference(value = "tarjeta-pago")
    private List<Pago> pagos = new ArrayList<>();
}
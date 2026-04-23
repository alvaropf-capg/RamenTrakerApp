package com.apf05.RamenProject.ramen.consumo.model;

import com.apf05.RamenProject.ramen.base.model.RamenBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "ramen_consumido")
@Getter
@Setter
@NoArgsConstructor
public class RamenConsumido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Relación ManyToOne con RamenBase.
     * Cada consumo pertenece a un tipo de ramen.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ramen_base_id", nullable = false)
    @NotNull(message = "El consumo debe pertenecer a un RamenBase existente.")
    private RamenBase ramenBase;

    /**
     * Fecha en la que se consumió el ramen.
     */
    @Column(nullable = false)
    @NotNull(message = "La fecha de consumo es obligatoria.")
    private LocalDate fecha;

    /**
     * Calificación del ramen ese día (0 a 10).
     */
    @Min(value = 0, message = "La calificación mínima es 0.")
    @Max(value = 10, message = "La calificación máxima es 10.")
    private Integer notaCalificacion;

    /**
     * Anotaciones personales del consumo.
     */
    @Size(max = 500, message = "Las anotaciones no pueden superar los 500 caracteres.")
    private String anotaciones;

    /**
     * Foto del consumo.
     * - Obligatoria si es casero
     * - Opcional si NO es casero y sustituye temporalmente la foto base
     */
    private String fotoConsumo;
}

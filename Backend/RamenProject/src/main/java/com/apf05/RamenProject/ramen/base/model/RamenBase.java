package com.apf05.RamenProject.ramen.base.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "ramen_base")
@Getter
@Setter
@NoArgsConstructor
public class RamenBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Nombre del ramen
    @NotBlank(message = "El nombre del ramen no puede estar vacío.")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres.")
    @Column(nullable = false)
    private String nombre;

    //Marca
    @NotBlank(message = "La marca no puede estar vacía.")
    @Size(max = 100, message = "La marca no puede superar los 100 caracteres.")
    @Column(nullable = false)
    private String marca;

    //Indica si es picante o no
    @Column(nullable = false)
    private boolean picante;

    // Indica si el ramen es casero o no
    // Si es casero → NO usa fotoBase; la foto estará en cada consumo
    @Column(nullable = false)
    private boolean casero;

    // Ruta de la foto base (solo si casero == false)
    // Si es null o string vacío → se usará imagen por defecto
    private String fotoBase;

    // Fecha en la que se registró este ramen en la app
    @Column(nullable = false)
    private LocalDate fechaCreacion;

    // Asignar fechaCreacion automáticamente al guardar
    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDate.now();

    }
}

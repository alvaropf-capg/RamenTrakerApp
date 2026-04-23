package com.apf05.RamenProject.ramen.base.model.DTOs;

import java.time.LocalDate;

public record RamenBaseDTO(
        Long id,
        String nombre,
        String marca,
        boolean picante,
        boolean casero,
        String fotoBase,
        LocalDate fechaCreacion
) {}


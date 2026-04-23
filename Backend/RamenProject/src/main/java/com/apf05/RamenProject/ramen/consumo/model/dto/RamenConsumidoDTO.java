package com.apf05.RamenProject.ramen.consumo.model.dto;

import java.time.LocalDate;

public record RamenConsumidoDTO(

        Long id,

        Long ramenBaseId,

        String nombreRamenBase,

        LocalDate fecha,

        Integer notaCalificacion,

        String anotaciones,

        String marca,       // ✅ NUEVO
        Boolean picante,    // ✅ NUEVO
        Boolean casero,     // ✅ NUEVO

        String fotoBase,

        String fotoConsumo

) {}
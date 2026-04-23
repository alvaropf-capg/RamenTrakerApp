package com.apf05.RamenProject.ramen.consumo.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateRamenConsumidoDTO(

        @NotNull(message = "Debes indicar a qué ramen base pertenece el consumo.")
        Long ramenBaseId,

        @NotNull(message = "La fecha de consumo es obligatoria.")
        LocalDate fecha,

        @Min(value = 0, message = "La calificación mínima es 0.")
        @Max(value = 10, message = "La calificación máxima es 10.")
        Integer notaCalificacion,

        @Size(max = 500, message = "Las anotaciones no pueden superar los 500 caracteres.")
        String anotaciones

) {}

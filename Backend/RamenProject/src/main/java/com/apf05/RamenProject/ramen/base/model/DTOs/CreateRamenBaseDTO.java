package com.apf05.RamenProject.ramen.base.model.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateRamenBaseDTO(

        @NotBlank(message = "El nombre no puede estar vacío.")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres.")
        String nombre,

        @NotBlank(message = "La marca no puede estar vacía.")
        @Size(max = 100, message = "La marca no puede superar los 100 caracteres.")
        String marca,

        @NotNull(message = "Debes indicar si es picante o no.")
        Boolean picante,

        @NotNull(message = "Debes indicar si el ramen es casero o no.")
        Boolean casero

) {}


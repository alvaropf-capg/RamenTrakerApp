package com.apf05.RamenProject.ramen.base.model.DTOs;

import jakarta.validation.constraints.Size;

public record UpdateRamenBaseDTO(

        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres.")
        String nombre,

        @Size(max = 100, message = "La marca no puede superar los 100 caracteres.")
        String marca,

        Boolean picante,
        Boolean casero

) {}


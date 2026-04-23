package com.apf05.RamenProject.stats.model.DTOs;

public record TopRamenDTO(
        Long ramenBaseId,
        String nombre,
        long vecesComido
) {}

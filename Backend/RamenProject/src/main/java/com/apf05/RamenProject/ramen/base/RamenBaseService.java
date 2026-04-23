package com.apf05.RamenProject.ramen.base;

import com.apf05.RamenProject.ramen.base.model.DTOs.CreateRamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.DTOs.RamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.DTOs.UpdateRamenBaseDTO;

import java.util.List;

public interface RamenBaseService {

    /**
     * Crear un nuevo ramen base.
     */
    RamenBaseDTO createRamenBase(CreateRamenBaseDTO dto);

    /**
     * Obtener un ramen base por su id.
     */
    RamenBaseDTO getRamenBaseById(Long id);

    /**
     * Obtener todos los ramen base.
     */
    List<RamenBaseDTO> getAllRamenBase();

    /**
     * Actualizar un ramen base existente.
     */
    RamenBaseDTO updateRamenBase(Long id, UpdateRamenBaseDTO dto);

    /**
     * Eliminar un ramen base por id.
     */
    void deleteRamenBase(Long id);

    /**
     * Comprobar si existe un ramen base por nombre (evitar duplicados).
     */
    boolean existsByNombre(String nombre);

    /**
     * ✅ Eliminar un ramen base y TODOS sus consumos asociados.
     */
    void deleteRamenBaseAndConsumos(Long id);
}
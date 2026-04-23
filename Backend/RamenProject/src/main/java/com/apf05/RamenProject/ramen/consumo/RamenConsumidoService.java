package com.apf05.RamenProject.ramen.consumo;

import com.apf05.RamenProject.ramen.consumo.model.dto.CreateRamenConsumidoDTO;
import com.apf05.RamenProject.ramen.consumo.model.dto.RamenConsumidoDTO;
import com.apf05.RamenProject.ramen.consumo.model.dto.UpdateRamenConsumidoDTO;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

public interface RamenConsumidoService {

    /**
     * Crear un nuevo registro de ramen consumido.
     */
    RamenConsumidoDTO createRamenConsumido(CreateRamenConsumidoDTO dto);

    /**
     * Obtener un registro de consumo por ID.
     */
    RamenConsumidoDTO getRamenConsumidoById(Long id);

    /**
     * Obtener todos los consumos ordenados de más reciente a más antiguo.
     */
    List<RamenConsumidoDTO> getAllRamenConsumidos();

    /**
     * Obtener todos los consumos en una fecha concreta (para el calendario).
     */
    List<RamenConsumidoDTO> getRamenConsumidosByFecha(LocalDate fecha);

    /**
     * Contar cuántos ramen fueron consumidos en una fecha concreta.
     */
    long countRamenConsumidosByFecha(LocalDate fecha);

    /**
     * Eliminar un registro de consumo.
     */
    void deleteRamenConsumido(Long id);

    /**
     * SUbir foto
     */
    RamenConsumidoDTO updateFoto(Long id, MultipartFile file);

    RamenConsumidoDTO updateRamenConsumido(Long id, UpdateRamenConsumidoDTO dto);

}

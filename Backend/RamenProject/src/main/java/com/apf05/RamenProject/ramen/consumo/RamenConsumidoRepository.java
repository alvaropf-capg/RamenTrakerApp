package com.apf05.RamenProject.ramen.consumo;

import com.apf05.RamenProject.ramen.consumo.model.RamenConsumido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RamenConsumidoRepository extends JpaRepository<RamenConsumido, Long> {

    // ✅ obtener consumos de un día (ya lo tenías)
    List<RamenConsumido> findByFecha(LocalDate fecha);

    // ✅ historial
    List<RamenConsumido> findAllByOrderByFechaDesc();

    // ✅ contar consumos de un día
    long countByFecha(LocalDate fecha);

    // ✅🔥 NECESARIO para borrado EN CASCADA
    void deleteByRamenBaseId(Long ramenBaseId);

    // ✅🔥 NECESARIO para mostrar:
    // "Se borrarán 4 ramenes consumidos"
    long countByRamenBaseId(Long ramenBaseId);
}
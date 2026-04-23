package com.apf05.RamenProject.ramen.base;

import com.apf05.RamenProject.ramen.base.model.RamenBase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RamenBaseRepository extends JpaRepository<RamenBase, Long> {

    // Buscar por nombre (útil para validaciones y búsqueda)
    boolean existsByNombreIgnoreCase(String nombre);

    // Buscar por marca
    boolean existsByMarcaIgnoreCase(String marca);

}
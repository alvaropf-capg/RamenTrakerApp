package com.apf05.RamenProject.ramen.base;

import com.apf05.RamenProject.ramen.base.model.DTOs.CreateRamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.DTOs.RamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.DTOs.UpdateRamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.RamenBase;
import com.apf05.RamenProject.ramen.consumo.RamenConsumidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RamenBaseServiceImpl implements RamenBaseService {

    private final RamenBaseRepository repository;
    private final RamenConsumidoRepository consumoRepository;

    private static final String FOTO_DEFAULT_NO_CASERO = "uploads/defaults/base_no_casero.jpg";
    private static final String FOTO_DEFAULT_CASERO = "uploads/defaults/base_casero.jpg";

    @Autowired
    public RamenBaseServiceImpl(
            RamenBaseRepository repository,
            RamenConsumidoRepository consumoRepository
    ) {
        this.repository = repository;
        this.consumoRepository = consumoRepository;
    }

    // CREATE
    @Override
    public RamenBaseDTO createRamenBase(CreateRamenBaseDTO dto) {

        if (repository.existsByNombreIgnoreCase(dto.nombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un ramen con el nombre: " + dto.nombre()
            );
        }

        RamenBase entity = new RamenBase();
        entity.setNombre(dto.nombre());
        entity.setMarca(dto.marca());
        entity.setCasero(dto.casero());
        entity.setPicante(dto.picante());
        entity.setFotoBase(dto.casero() ? FOTO_DEFAULT_CASERO : FOTO_DEFAULT_NO_CASERO);

        return toDTO(repository.save(entity));
    }

    // GET BY ID
    @Override
    public RamenBaseDTO getRamenBaseById(Long id) {
        RamenBase entity = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("No existe un ramen con ID: " + id)
                );
        return toDTO(entity);
    }

    // GET ALL
    @Override
    public List<RamenBaseDTO> getAllRamenBase() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // UPDATE
    @Override
    public RamenBaseDTO updateRamenBase(Long id, UpdateRamenBaseDTO dto) {

        RamenBase entity = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("No existe ramen con ID: " + id)
                );

        if (dto.nombre() != null) entity.setNombre(dto.nombre());
        if (dto.marca() != null) entity.setMarca(dto.marca());
        if (dto.picante() != null) entity.setPicante(dto.picante());
        if (dto.casero() != null) entity.setCasero(dto.casero());

        if (dto.casero() != null) {
            if (dto.casero()) {
                entity.setFotoBase(FOTO_DEFAULT_CASERO);
            } else if (entity.getFotoBase() == null || entity.getFotoBase().contains("defaults")) {
                entity.setFotoBase(FOTO_DEFAULT_NO_CASERO);
            }
        }

        return toDTO(repository.save(entity));
    }

    // DELETE simple
    @Override
    public void deleteRamenBase(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No existe ramen con ID: " + id);
        }
        repository.deleteById(id);
    }

    // ✅ DELETE EN CASCADA — ⚠️ AHORA CON TRANSACCIÓN REAL
    @Override
    @Transactional
    public void deleteRamenBaseAndConsumos(Long id) {

        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No existe ramen con ID: " + id);
        }

        // ✅ 1. Borrar consumos asociados
        consumoRepository.deleteByRamenBaseId(id);

        // ✅ 2. Borrar ramen base
        repository.deleteById(id);
    }

    @Override
    public boolean existsByNombre(String nombre) {
        return repository.existsByNombreIgnoreCase(nombre);
    }

    private RamenBaseDTO toDTO(RamenBase entity) {
        return new RamenBaseDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getMarca(),
                entity.isPicante(),
                entity.isCasero(),
                entity.getFotoBase(),
                entity.getFechaCreacion()
        );
    }
}
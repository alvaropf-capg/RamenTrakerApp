package com.apf05.RamenProject.ramen.consumo;

import com.apf05.RamenProject.config.FileStorageService;
import com.apf05.RamenProject.ramen.base.RamenBaseRepository;
import com.apf05.RamenProject.ramen.base.model.RamenBase;
import com.apf05.RamenProject.ramen.consumo.model.RamenConsumido;
import com.apf05.RamenProject.ramen.consumo.model.dto.CreateRamenConsumidoDTO;
import com.apf05.RamenProject.ramen.consumo.model.dto.RamenConsumidoDTO;
import com.apf05.RamenProject.ramen.consumo.model.dto.UpdateRamenConsumidoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@Service
public class RamenConsumidoServiceImpl implements RamenConsumidoService {

    private final RamenConsumidoRepository repository;
    private final RamenBaseRepository ramenBaseRepository;
    private final FileStorageService fileStorageService;

    @Autowired
    public RamenConsumidoServiceImpl(
            RamenConsumidoRepository repository,
            RamenBaseRepository ramenBaseRepository,
            FileStorageService fileStorageService
    ) {
        this.repository = repository;
        this.ramenBaseRepository = ramenBaseRepository;
        this.fileStorageService = fileStorageService;
    }

    // =========================================================
    // CREATE
    // =========================================================
    @Override
    public RamenConsumidoDTO createRamenConsumido(CreateRamenConsumidoDTO dto) {

        RamenBase base = ramenBaseRepository.findById(dto.ramenBaseId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un ramen base con ID: " + dto.ramenBaseId()
                ));

        RamenConsumido entity = new RamenConsumido();
        entity.setRamenBase(base);
        entity.setFecha(dto.fecha());
        entity.setNotaCalificacion(dto.notaCalificacion());
        entity.setAnotaciones(dto.anotaciones());
        entity.setFotoConsumo(null);

        RamenConsumido saved = repository.save(entity);
        return toDTO(saved);
    }

    // =========================================================
    // GET BY ID
    // =========================================================
    @Override
    public RamenConsumidoDTO getRamenConsumidoById(Long id) {
        RamenConsumido entity = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("No existe un consumo con ID: " + id)
                );
        return toDTO(entity);
    }

    // =========================================================
    // GET ALL
    // =========================================================
    @Override
    public List<RamenConsumidoDTO> getAllRamenConsumidos() {
        return repository.findAllByOrderByFechaDesc()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // =========================================================
    // GET BY FECHA
    // =========================================================
    @Override
    public List<RamenConsumidoDTO> getRamenConsumidosByFecha(LocalDate fecha) {
        return repository.findByFecha(fecha)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // =========================================================
    // COUNT
    // =========================================================
    @Override
    public long countRamenConsumidosByFecha(LocalDate fecha) {
        return repository.countByFecha(fecha);
    }

    // =========================================================
    // ✅ UPDATE (CORREGIDO)
    // =========================================================
    @Override
    public RamenConsumidoDTO updateRamenConsumido(Long id, UpdateRamenConsumidoDTO dto) {

        RamenConsumido entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe consumo con ID: " + id));

        if (dto.notaCalificacion() != null)
            entity.setNotaCalificacion(dto.notaCalificacion());

        if (dto.anotaciones() != null)
            entity.setAnotaciones(dto.anotaciones());

        // ✅ guardar cambios
        RamenConsumido saved = repository.save(entity);

        // ✅ recargar entidad COMPLETA (clave para Angular)
        RamenConsumido reloaded = repository.findById(saved.getId())
                .orElseThrow(() -> new IllegalArgumentException("Error al recargar consumo actualizado."));

        return toDTO(reloaded);
    }

    // =========================================================
    // DELETE
    // =========================================================
    @Override
    public void deleteRamenConsumido(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No existe un consumo con ID: " + id);
        }
        repository.deleteById(id);
    }

    // =========================================================
    // ✅ SUBIR FOTO (CORREGIDO)
    // =========================================================
    @Override
    public RamenConsumidoDTO updateFoto(Long id, MultipartFile file) {

        RamenConsumido entity = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("No existe un consumo con ID: " + id)
                );

        try {
            String savedPath = fileStorageService.saveFotoConsumo(id, file);
            entity.setFotoConsumo(savedPath);
            repository.save(entity);

        } catch (Exception e) {
            throw new RuntimeException("Error al guardar la foto del consumo", e);
        }

        // ✅ recargar entidad COMPLETA
        RamenConsumido reloaded = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Error al recargar consumo tras subir foto."));

        return toDTO(reloaded);
    }

    // =========================================================
    // ✅ MAPPER (NO ModelMapper)
    // =========================================================
    public RamenConsumidoDTO toDTO(RamenConsumido consumo) {
        return new RamenConsumidoDTO(
                consumo.getId(),
                consumo.getRamenBase().getId(),
                consumo.getRamenBase().getNombre(),
                consumo.getFecha(),
                consumo.getNotaCalificacion(),
                consumo.getAnotaciones(),
                consumo.getRamenBase().getMarca(),
                consumo.getRamenBase().isPicante(),
                consumo.getRamenBase().isCasero(),
                consumo.getRamenBase().getFotoBase(),
                consumo.getFotoConsumo()
        );
    }
}
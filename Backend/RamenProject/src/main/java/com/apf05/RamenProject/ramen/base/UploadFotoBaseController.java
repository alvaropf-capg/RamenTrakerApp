package com.apf05.RamenProject.ramen.base;

import com.apf05.RamenProject.config.FileStorageService;
import com.apf05.RamenProject.ramen.base.model.DTOs.RamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.RamenBase;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/ramen/base")
@CrossOrigin(origins = "*")
public class UploadFotoBaseController {

    private final RamenBaseRepository repository;
    private final FileStorageService storageService;
    private final ModelMapper modelMapper;

    @Autowired
    public UploadFotoBaseController(
            RamenBaseRepository repository,
            FileStorageService storageService,
            ModelMapper modelMapper
    ) {
        this.repository = repository;
        this.storageService = storageService;
        this.modelMapper = modelMapper;
    }

    /**
     * Subir la foto base de un ramen (solo si NO es casero).
     */
    @PostMapping("/{id}/foto")
    public RamenBaseDTO uploadFotoBase(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file
    ) {

        // Obtener el ramen
        RamenBase ramen = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe ramen con ID: " + id));

        // Validación: si es casero → NO tiene foto base
        if (ramen.isCasero()) {
            throw new IllegalArgumentException("Los ramen caseros no tienen foto base. La foto se sube en el consumo.");
        }

        // Guardar foto en: /uploads/ramen_base/
        String ruta = storageService.storeFile(file, "ramen_base");

        // Guardar nueva ruta en la entidad
        ramen.setFotoBase(ruta);
        RamenBase saved = repository.save(ramen);

        return modelMapper.map(saved, RamenBaseDTO.class);
    }
}
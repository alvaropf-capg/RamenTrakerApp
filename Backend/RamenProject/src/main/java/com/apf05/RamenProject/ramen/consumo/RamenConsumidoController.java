package com.apf05.RamenProject.ramen.consumo;

import com.apf05.RamenProject.ramen.consumo.model.dto.CreateRamenConsumidoDTO;
import com.apf05.RamenProject.ramen.consumo.model.dto.RamenConsumidoDTO;
import com.apf05.RamenProject.ramen.consumo.model.dto.UpdateRamenConsumidoDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ramen/consumo")
@CrossOrigin(origins = "*")
public class RamenConsumidoController {

    private final RamenConsumidoService service;

    @Autowired
    public RamenConsumidoController(RamenConsumidoService service) {
        this.service = service;
    }

    @PostMapping
    public RamenConsumidoDTO create(@Valid @RequestBody CreateRamenConsumidoDTO dto) {
        return service.createRamenConsumido(dto);
    }

    @GetMapping("/{id}")
    public RamenConsumidoDTO getById(@PathVariable Long id) {
        return service.getRamenConsumidoById(id);
    }

    @GetMapping
    public List<RamenConsumidoDTO> getAll() {
        return service.getAllRamenConsumidos();
    }

    @GetMapping("/fecha/{fecha}")
    public List<RamenConsumidoDTO> getByFecha(@PathVariable LocalDate fecha) {
        return service.getRamenConsumidosByFecha(fecha);
    }

    @GetMapping("/count/{fecha}")
    public long countByFecha(@PathVariable LocalDate fecha) {
        return service.countRamenConsumidosByFecha(fecha);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteRamenConsumido(id);
    }

    @PostMapping("/{id}/foto")
    public RamenConsumidoDTO uploadFoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file
    ) {
        return service.updateFoto(id, file);
    }

    @PutMapping("/{id}")
    public RamenConsumidoDTO updateConsumo(
            @PathVariable Long id,
            @RequestBody UpdateRamenConsumidoDTO dto
    ) {
        return service.updateRamenConsumido(id, dto);
    }
}
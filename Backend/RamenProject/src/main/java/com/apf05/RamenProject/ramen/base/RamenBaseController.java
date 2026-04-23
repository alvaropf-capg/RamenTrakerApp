package com.apf05.RamenProject.ramen.base;

import com.apf05.RamenProject.ramen.base.model.DTOs.CreateRamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.DTOs.RamenBaseDTO;
import com.apf05.RamenProject.ramen.base.model.DTOs.UpdateRamenBaseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ramen/base")
@CrossOrigin(origins = "*")
public class RamenBaseController {

    private final RamenBaseService service;

    @Autowired
    public RamenBaseController(RamenBaseService service) {
        this.service = service;
    }

    @PostMapping
    public RamenBaseDTO create(@Valid @RequestBody CreateRamenBaseDTO dto) {
        return service.createRamenBase(dto);
    }

    @GetMapping("/{id}")
    public RamenBaseDTO getById(@PathVariable Long id) {
        return service.getRamenBaseById(id);
    }

    @GetMapping
    public List<RamenBaseDTO> getAll() {
        return service.getAllRamenBase();
    }

    @PutMapping("/{id}")
    public RamenBaseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRamenBaseDTO dto) {
        return service.updateRamenBase(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteRamenBase(id);
    }

    @DeleteMapping("/{id}/cascade")
    public void deleteCascade(@PathVariable Long id) {
        service.deleteRamenBaseAndConsumos(id);
    }
}

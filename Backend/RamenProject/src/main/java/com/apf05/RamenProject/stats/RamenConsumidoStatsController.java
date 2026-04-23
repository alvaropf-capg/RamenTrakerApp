package com.apf05.RamenProject.stats;

import com.apf05.RamenProject.stats.model.DTOs.DiasDesdeUltimoRamenDTO;
import com.apf05.RamenProject.stats.model.DTOs.RamenStatsAnualDTO;
import com.apf05.RamenProject.stats.model.DTOs.RamenStatsMesDTO;
import com.apf05.RamenProject.stats.model.DTOs.TopRamenDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ramen/stats")
@CrossOrigin(origins = "*")
public class RamenConsumidoStatsController {

    private final RamenConsumidoStatsService service;

    @Autowired
    public RamenConsumidoStatsController(RamenConsumidoStatsService service) {
        this.service = service;
    }

    @GetMapping("/mes/{year}")
    public List<RamenStatsMesDTO> statsMes(@PathVariable int year) {
        return service.getStatsPorMes(year);
    }

    @GetMapping("/anual")
    public List<RamenStatsAnualDTO> statsAnual() {
        return service.getStatsAnuales();
    }

    @GetMapping("/top3")
    public List<TopRamenDTO> top3() {
        return service.getTop3RamenMasComidos();
    }

    @GetMapping("/dias_ultimo")
    public DiasDesdeUltimoRamenDTO diasDesdeUltimo() {
        return service.getDiasDesdeUltimoRamen();
    }

    @GetMapping("/total")
    public long totalConsumos() {
        return service.getTotalConsumido();
    }
}

package com.apf05.RamenProject.stats;

import com.apf05.RamenProject.stats.model.DTOs.DiasDesdeUltimoRamenDTO;
import com.apf05.RamenProject.stats.model.DTOs.RamenStatsAnualDTO;
import com.apf05.RamenProject.stats.model.DTOs.RamenStatsMesDTO;
import com.apf05.RamenProject.stats.model.DTOs.TopRamenDTO;

import java.util.List;

public interface RamenConsumidoStatsService {

    List<RamenStatsMesDTO> getStatsPorMes(int year);

    List<RamenStatsAnualDTO> getStatsAnuales();

    List<TopRamenDTO> getTop3RamenMasComidos();

    DiasDesdeUltimoRamenDTO getDiasDesdeUltimoRamen();

    long getTotalConsumido();
}

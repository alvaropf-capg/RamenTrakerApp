package com.apf05.RamenProject.stats;

import com.apf05.RamenProject.ramen.consumo.RamenConsumidoRepository;
import com.apf05.RamenProject.ramen.consumo.model.RamenConsumido;
import com.apf05.RamenProject.stats.model.DTOs.DiasDesdeUltimoRamenDTO;
import com.apf05.RamenProject.stats.model.DTOs.RamenStatsAnualDTO;
import com.apf05.RamenProject.stats.model.DTOs.RamenStatsMesDTO;
import com.apf05.RamenProject.stats.model.DTOs.TopRamenDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RamenConsumidoStatsServiceImpl implements RamenConsumidoStatsService {

    private final RamenConsumidoRepository repository;

    @Autowired
    public RamenConsumidoStatsServiceImpl(RamenConsumidoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<RamenStatsMesDTO> getStatsPorMes(int year) {
        List<RamenConsumido> consumos = repository.findAll();

        Map<Integer, Long> agrupado = consumos.stream()
                .filter(c -> c.getFecha().getYear() == year)
                .collect(Collectors.groupingBy(
                        c -> c.getFecha().getMonthValue(),
                        Collectors.counting()
                ));

        List<RamenStatsMesDTO> resultado = new ArrayList<>();
        for (int mes = 1; mes <= 12; mes++) {
            long cantidad = agrupado.getOrDefault(mes, 0L);
            resultado.add(new RamenStatsMesDTO(year, mes, cantidad));
        }

        return resultado;
    }

    @Override
    public List<RamenStatsAnualDTO> getStatsAnuales() {
        List<RamenConsumido> consumos = repository.findAll();

        return consumos.stream()
                .collect(Collectors.groupingBy(
                        c -> c.getFecha().getYear(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .map(e -> new RamenStatsAnualDTO(e.getKey(), e.getValue()))
                .sorted(Comparator.comparing(RamenStatsAnualDTO::year))
                .toList();
    }

    @Override
    public List<TopRamenDTO> getTop3RamenMasComidos() {
        List<RamenConsumido> consumos = repository.findAll();

        return consumos.stream()
                .collect(Collectors.groupingBy(c -> c.getRamenBase().getId(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(3)
                .map(e -> new TopRamenDTO(
                        e.getKey(),
                        consumos.stream()
                                .filter(c -> c.getRamenBase().getId().equals(e.getKey()))
                                .findFirst().get().getRamenBase().getNombre(),
                        e.getValue()
                ))
                .toList();
    }

    @Override
    public DiasDesdeUltimoRamenDTO getDiasDesdeUltimoRamen() {
        List<RamenConsumido> consumos = repository.findAllByOrderByFechaDesc();

        if (consumos.isEmpty()) {
            return new DiasDesdeUltimoRamenDTO(-1);
        }

        LocalDate ultimo = consumos.get(0).getFecha();
        long dias = ChronoUnit.DAYS.between(ultimo, LocalDate.now());

        return new DiasDesdeUltimoRamenDTO(dias);
    }

    @Override
    public long getTotalConsumido() {
        return repository.count();
    }
}

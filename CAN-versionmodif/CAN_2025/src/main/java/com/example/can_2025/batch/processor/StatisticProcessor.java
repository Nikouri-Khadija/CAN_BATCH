package com.example.can_2025.batch.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.dto.StatisticDTO;
import com.example.can_2025.model.entity.Statistic;

@Component
public class StatisticProcessor implements ItemProcessor<StatisticDTO, Statistic> {

    @Override
    public Statistic process(StatisticDTO dto) throws Exception {
        Statistic statistic = new Statistic();
        statistic.setMatchId(dto.getMatchId());
        statistic.setCount(dto.getCount());
        return statistic;
    }
}


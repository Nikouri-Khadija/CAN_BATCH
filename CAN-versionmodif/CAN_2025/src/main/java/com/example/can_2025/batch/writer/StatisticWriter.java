package com.example.can_2025.batch.writer;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.entity.Statistic;
import com.example.can_2025.repository.StatisticRepository;

@Component
public class StatisticWriter implements ItemWriter<Statistic> {

    private final StatisticRepository repository;

    // Injection par constructeur
    public StatisticWriter(StatisticRepository repository) {
        this.repository = repository;
    }

    @Override
    public void write(Chunk<? extends Statistic> chunk) throws Exception {
        repository.saveAll(chunk.getItems());
    }
}


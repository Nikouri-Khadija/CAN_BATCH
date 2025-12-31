package com.example.can_2025.batch.writer;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.entity.Spectator;
import com.example.can_2025.repository.SpectatorRepository;

@Component
public class SpectatorWriter implements ItemWriter<Spectator> {

    private final SpectatorRepository repository;

    // Injection par constructeur
    public SpectatorWriter(SpectatorRepository repository) {
        this.repository = repository;
    }

    @Override
    public void write(Chunk<? extends Spectator> chunk) throws Exception {
        repository.saveAll(chunk.getItems());
    }
}
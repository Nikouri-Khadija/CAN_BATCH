package com.example.can_2025.batch.writer;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.entity.Entry;
import com.example.can_2025.repository.EntryRepository;

@Component
public class EntryWriter implements ItemWriter<Entry> {

    private final EntryRepository repository;

    // Injection par constructeur
    public EntryWriter(EntryRepository repository) {
        this.repository = repository;
    }

    @Override
    public void write(Chunk<? extends Entry> chunk) throws Exception {
        repository.saveAll(chunk.getItems());
    }
}

package com.example.can_2025.batch.reader;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.springframework.batch.item.ItemReader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.dto.EntryDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.DeserializationFeature;

@Component
public class JsonEntryReader implements ItemReader<EntryDTO> {

    private Iterator<EntryDTO> entryIterator;

    public JsonEntryReader() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            objectMapper.disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);

            List<EntryDTO> entries = objectMapper.readValue(
                    new ClassPathResource("data/entries.json").getInputStream(),
                    new TypeReference<List<EntryDTO>>() {}
            );

            entryIterator = entries.iterator();
        } catch (IOException e) {
            throw new RuntimeException("Impossible de lire le fichier JSON", e);
        }
    }

    @Override
    public EntryDTO read() {
        if (entryIterator != null && entryIterator.hasNext()) {
            return entryIterator.next();
        }
        return null;
    }
}

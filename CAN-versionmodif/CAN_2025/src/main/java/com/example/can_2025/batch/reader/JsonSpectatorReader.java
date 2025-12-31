package com.example.can_2025.batch.reader;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.springframework.batch.item.ItemReader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.dto.SpectatorDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule; // <-- ajout
import com.fasterxml.jackson.databind.DeserializationFeature;

@Component
public class JsonSpectatorReader implements ItemReader<SpectatorDTO> {

    private Iterator<SpectatorDTO> spectatorIterator;

    public JsonSpectatorReader() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();

            // gérer LocalDateTime
            objectMapper.registerModule(new JavaTimeModule());
            objectMapper.disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);

            List<SpectatorDTO> spectators = objectMapper.readValue(
                    new ClassPathResource("data/spectators.json").getInputStream(),
                    new TypeReference<List<SpectatorDTO>>() {});

            spectatorIterator = spectators.iterator();
        } catch (IOException e) {
            throw new RuntimeException("Impossible de lire le fichier JSON", e);
        }
    }

    @Override
    public SpectatorDTO read() {
        if (spectatorIterator != null && spectatorIterator.hasNext()) {
            return spectatorIterator.next();
        }
        return null;
    }
}

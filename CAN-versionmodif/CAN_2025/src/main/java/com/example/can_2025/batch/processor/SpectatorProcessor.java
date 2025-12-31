package com.example.can_2025.batch.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.can_2025.batch.strategy.ClassificationFactory;
import com.example.can_2025.batch.strategy.ClassificationStrategy;
import com.example.can_2025.model.dto.SpectatorDTO;
import com.example.can_2025.model.entity.Spectator;

@Component
public class SpectatorProcessor
        implements ItemProcessor<SpectatorDTO, Spectator> {

    @Autowired
    private ClassificationFactory classificationFactory;

    @Override
    public Spectator process(SpectatorDTO dto) {

        Spectator s = new Spectator();
        s.setSpectatorId(dto.getSpectatorId());
        s.setAge(dto.getAge());
        s.setNationality(dto.getNationality());
        s.setTicketType(dto.getTicketType());

        int matches = 1; // simplifié
        s.setTotalMatches(matches);

        ClassificationStrategy strategy =
                classificationFactory.getStrategy(matches);

        s.setCategory(strategy.classify(matches));

        return s;
    }
}

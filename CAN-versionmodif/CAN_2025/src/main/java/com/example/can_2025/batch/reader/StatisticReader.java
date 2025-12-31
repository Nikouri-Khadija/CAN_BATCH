package com.example.can_2025.batch.reader;

import com.example.can_2025.model.dto.StatisticDTO;
import com.example.can_2025.repository.EntryRepository;
import org.springframework.batch.item.ItemReader;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.List;

@Component
public class StatisticReader implements ItemReader<StatisticDTO> {

    private final EntryRepository entryRepository;
    private Iterator<StatisticDTO> iterator;

    public StatisticReader(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public StatisticDTO read() {
        if (iterator == null) {
            List<StatisticDTO> stats =
                    entryRepository.countSpectatorsByMatch();
            iterator = stats.iterator();
        }
        return iterator.hasNext() ? iterator.next() : null;
    }
}

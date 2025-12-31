package com.example.can_2025.batch.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.dto.EntryDTO;
import com.example.can_2025.model.entity.Entry;

@Component
public class EntryProcessor implements ItemProcessor<EntryDTO, Entry> {

    @Override
    public Entry process(EntryDTO dto) throws Exception {
        Entry entry = new Entry();
        entry.setSpectatorId(dto.getSpectatorId());
        entry.setMatchId(dto.getMatchId());
        entry.setEntryTime(dto.getEntryTime());
        entry.setGate(dto.getGate());
        entry.setTicketNumber(dto.getTicketNumber());
        entry.setTribune(dto.getTribune());
        entry.setBloc(dto.getBloc());
        entry.setRang(dto.getRang());
        entry.setSiege(dto.getSiege());
        return entry;
    }
}

package com.example.can_2025.repository;

import com.example.can_2025.model.dto.StatisticDTO;
import com.example.can_2025.model.entity.Entry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EntryRepository extends JpaRepository<Entry, Long> {

    @Query("SELECT new com.example.can_2025.model.dto.StatisticDTO(e.matchId, COUNT(e)) " +
            "FROM Entry e GROUP BY e.matchId")
    List<StatisticDTO> countSpectatorsByMatch();
}

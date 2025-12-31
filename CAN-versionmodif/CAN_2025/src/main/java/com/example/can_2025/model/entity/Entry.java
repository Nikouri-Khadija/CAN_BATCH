package com.example.can_2025.model.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String spectatorId;
    private String matchId;

    private LocalDateTime entryTime;
    private String ticketNumber;
    private String gate;

    private String tribune;
    private String bloc;
    private Integer rang;
    private Integer siege;
}

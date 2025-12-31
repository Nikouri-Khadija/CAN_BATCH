package com.example.can_2025.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.Data;

@Entity
@Data
public class Spectator {

    @Id
    private String spectatorId;

    private Integer age;
    private String nationality;
    private String ticketType;

    private Integer totalMatches;
    private String category;
}

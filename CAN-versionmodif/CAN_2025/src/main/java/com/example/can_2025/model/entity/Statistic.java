package com.example.can_2025.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "statistic")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Statistic {

    @Id
    private String matchId; // ici on utilise matchId comme clé primaire

    private Long count;     // nombre de spectateurs
}

package com.example.can_2025.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.can_2025.model.entity.Spectator;

@Repository
public interface SpectatorRepository extends JpaRepository<Spectator, Long> {
}
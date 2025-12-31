package com.example.can_2025.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.can_2025.model.entity.Statistic;

public interface StatisticRepository extends JpaRepository<Statistic, String> {
}

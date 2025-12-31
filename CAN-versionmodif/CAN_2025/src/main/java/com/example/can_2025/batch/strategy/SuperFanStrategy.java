package com.example.can_2025.batch.strategy;

import org.springframework.stereotype.Component;

@Component
public class SuperFanStrategy implements ClassificationStrategy {

    @Override
    public String classify(int m) {
        return "Super fan";
    }
}

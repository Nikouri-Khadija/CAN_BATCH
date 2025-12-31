package com.example.can_2025.batch.strategy;

import org.springframework.stereotype.Component;

@Component
public class ClassificationFactory {

    private final FirstVisitStrategy firstVisit;
    private final OccasionalStrategy occasional;
    private final RegularStrategy regular;
    private final SuperFanStrategy superFan;

    public ClassificationFactory(FirstVisitStrategy firstVisit,
                                 OccasionalStrategy occasional,
                                 RegularStrategy regular,
                                 SuperFanStrategy superFan) {
        this.firstVisit = firstVisit;
        this.occasional = occasional;
        this.regular = regular;
        this.superFan = superFan;
    }

    public ClassificationStrategy getStrategy(int matches) {

        if (matches == 1) return firstVisit;
        if (matches <= 3) return occasional;
        if (matches <= 6) return regular;
        return superFan;
    }
}

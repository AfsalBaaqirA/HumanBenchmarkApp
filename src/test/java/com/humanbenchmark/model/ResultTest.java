package com.humanbenchmark.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultTest {
    @Test
    void aimResultStoresComputedMetrics() {
        AimResult result = new AimResult(30, 3, 90.9, 4500, 150);

        assertEquals(30, result.completedTargets());
        assertEquals(3, result.missedClicks());
        assertEquals(90.9, result.accuracyPercent(), 0.01);
        assertEquals(4500, result.elapsedMillis());
        assertEquals(150, result.averageResponseMillis());
    }

    @Test
    void memoryResultStoresLevelModeAndMistakes() {
        MemoryResult result = new MemoryResult(7, true, 2, 12000);

        assertEquals(7, result.level());
        assertEquals(true, result.hardMode());
        assertEquals(2, result.mistakes());
        assertEquals(12000, result.elapsedMillis());
    }
}

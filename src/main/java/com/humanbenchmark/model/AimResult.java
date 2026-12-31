package com.humanbenchmark.model;

public record AimResult(int completedTargets, int missedClicks, double accuracyPercent,
                        long elapsedMillis, long averageResponseMillis) {
}

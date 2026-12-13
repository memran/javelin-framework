package io.javelin.support;

import java.util.Optional;

public final class Num {
    private Num() {
    }

    public static int clamp(int value, int minInclusive, int maxInclusive) {
        requireRange(minInclusive, maxInclusive);
        return Math.min(Math.max(value, minInclusive), maxInclusive);
    }

    public static long clamp(long value, long minInclusive, long maxInclusive) {
        requireRange(minInclusive, maxInclusive);
        return Math.min(Math.max(value, minInclusive), maxInclusive);
    }

    public static double clamp(double value, double minInclusive, double maxInclusive) {
        requireRange(minInclusive, maxInclusive);
        return Math.min(Math.max(value, minInclusive), maxInclusive);
    }

    public static Optional<Integer> parseInt(String value) {
        if (Str.isBlank(value)) {
            return Optional.empty();
        }
        try {
            return Optional.of(Integer.parseInt(value.trim()));
        } catch (NumberFormatException exception) {
            return Optional.empty();
        }
    }

    public static Optional<Long> parseLong(String value) {
        if (Str.isBlank(value)) {
            return Optional.empty();
        }
        try {
            return Optional.of(Long.parseLong(value.trim()));
        } catch (NumberFormatException exception) {
            return Optional.empty();
        }
    }

    public static Optional<Double> parseDouble(String value) {
        if (Str.isBlank(value)) {
            return Optional.empty();
        }
        try {
            return Optional.of(Double.parseDouble(value.trim()));
        } catch (NumberFormatException exception) {
            return Optional.empty();
        }
    }

    public static int parseInt(String value, int fallback) {
        return parseInt(value).orElse(fallback);
    }

    public static long parseLong(String value, long fallback) {
        return parseLong(value).orElse(fallback);
    }

    public static double parseDouble(String value, double fallback) {
        return parseDouble(value).orElse(fallback);
    }

    private static void requireRange(long minInclusive, long maxInclusive) {
        if (minInclusive > maxInclusive) {
            throw new IllegalArgumentException("min must not exceed max");
        }
    }

    private static void requireRange(double minInclusive, double maxInclusive) {
        if (!(minInclusive <= maxInclusive)) {
            throw new IllegalArgumentException("min must not exceed max");
        }
    }
}

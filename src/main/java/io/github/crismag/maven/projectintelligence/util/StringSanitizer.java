package io.github.crismag.maven.projectintelligence.util;

public final class StringSanitizer {
    private StringSanitizer() {
    }

    public static String safe(String value, String fallback) {
        if (value == null || value.trim().isEmpty()) {
            return fallback;
        }
        return value.trim();
    }
}

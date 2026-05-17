package io.github.crismag.maven.projectintelligence.model;

public record ReadinessFinding(
        String ruleId,
        String title,
        ReadinessSeverity severity,
        boolean passed,
        String message,
        String suggestedFix) {
}

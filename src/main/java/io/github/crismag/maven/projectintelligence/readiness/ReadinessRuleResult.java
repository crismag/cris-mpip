package io.github.crismag.maven.projectintelligence.readiness;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;

public record ReadinessRuleResult(
        String ruleId,
        String title,
        ReadinessSeverity severity,
        boolean passed,
        String message,
        String suggestedFix) {
}

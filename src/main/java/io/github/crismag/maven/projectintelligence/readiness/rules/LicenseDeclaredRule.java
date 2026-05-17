package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class LicenseDeclaredRule implements ReadinessRule {
    @Override
    public String id() {
        return "license-declared";
    }

    @Override
    public String title() {
        return "License Declared";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getLicenses() != null && !project.getLicenses().isEmpty();
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.ERROR,
                passed,
                passed ? "At least one license is declared." : "No licenses declared in pom.xml.",
                "Add a <licenses> section with Apache 2.0 or your chosen license.");
    }
}

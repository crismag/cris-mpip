package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class DeveloperDeclaredRule implements ReadinessRule {
    @Override
    public String id() {
        return "developer-declared";
    }

    @Override
    public String title() {
        return "Developer Declared";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getDevelopers() != null && !project.getDevelopers().isEmpty();
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.INFO,
                passed,
                passed ? "Developer information is present." : "No developers are declared.",
                "Add at least one <developer> entry.");
    }
}

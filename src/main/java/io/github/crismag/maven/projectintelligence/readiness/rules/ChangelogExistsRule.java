package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class ChangelogExistsRule implements ReadinessRule {
    @Override
    public String id() {
        return "changelog-exists";
    }

    @Override
    public String title() {
        return "Changelog Exists";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = new File(baseDir, "CHANGELOG.md").isFile();
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.WARNING,
                passed,
                passed ? "CHANGELOG.md exists." : "CHANGELOG.md is missing.",
                "Add CHANGELOG.md at the repository root.");
    }
}

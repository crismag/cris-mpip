package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class ReadmeExistsRule implements ReadinessRule {
    @Override
    public String id() {
        return "readme-exists";
    }

    @Override
    public String title() {
        return "README Exists";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = new File(baseDir, "README.md").isFile();
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.WARNING,
                passed,
                passed ? "README.md exists." : "README.md is missing.",
                "Add README.md at the repository root.");
    }
}

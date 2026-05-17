package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class ScmDeclaredRule implements ReadinessRule {
    @Override
    public String id() {
        return "scm-declared";
    }

    @Override
    public String title() {
        return "SCM Declared";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getScm() != null
                && ((project.getScm().getConnection() != null && !project.getScm().getConnection().isBlank())
                        || (project.getScm().getUrl() != null && !project.getScm().getUrl().isBlank()));
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.WARNING,
                passed,
                passed ? "SCM information is present." : "SCM information is missing.",
                "Add <scm> metadata with connection and URL values.");
    }
}

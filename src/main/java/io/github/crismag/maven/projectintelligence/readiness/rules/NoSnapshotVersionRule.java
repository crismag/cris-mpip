package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class NoSnapshotVersionRule implements ReadinessRule {
    @Override
    public String id() {
        return "no-snapshot-version";
    }

    @Override
    public String title() {
        return "No Snapshot Version";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getVersion() != null && !project.getVersion().endsWith("-SNAPSHOT");
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.ERROR,
                passed,
                passed ? "Version is release-like." : "Project version ends with -SNAPSHOT.",
                "Use a non-SNAPSHOT version for release builds.");
    }
}

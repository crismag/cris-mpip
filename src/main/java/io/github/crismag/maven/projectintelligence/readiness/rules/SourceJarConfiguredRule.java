package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class SourceJarConfiguredRule implements ReadinessRule {
    @Override
    public String id() {
        return "source-jar-configured";
    }

    @Override
    public String title() {
        return "Source JAR Configured";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getBuild() != null
                && project.getBuild().getPlugins().stream().anyMatch(plugin -> "maven-source-plugin".equals(plugin.getArtifactId()));
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.WARNING,
                passed,
                passed ? "maven-source-plugin is configured." : "maven-source-plugin is not configured.",
                "Configure maven-source-plugin to publish sources.");
    }
}

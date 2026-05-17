package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class JavadocJarConfiguredRule implements ReadinessRule {
    @Override
    public String id() {
        return "javadoc-jar-configured";
    }

    @Override
    public String title() {
        return "Javadoc JAR Configured";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getBuild() != null
                && project.getBuild().getPlugins().stream().anyMatch(plugin -> "maven-javadoc-plugin".equals(plugin.getArtifactId()));
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.WARNING,
                passed,
                passed ? "maven-javadoc-plugin is configured." : "maven-javadoc-plugin is not configured.",
                "Configure maven-javadoc-plugin to publish javadocs.");
    }
}

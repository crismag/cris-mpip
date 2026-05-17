package io.github.crismag.maven.projectintelligence.readiness.rules;

import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRule;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import java.io.File;
import org.apache.maven.project.MavenProject;

public class SigningConfiguredRule implements ReadinessRule {
    @Override
    public String id() {
        return "signing-configured";
    }

    @Override
    public String title() {
        return "Signing Configured";
    }

    @Override
    public ReadinessRuleResult evaluate(MavenProject project, File baseDir) {
        boolean passed = project.getModel().getProfiles().stream().anyMatch(profile ->
                profile.getBuild() != null && profile.getBuild().getPlugins().stream().anyMatch(p -> "maven-gpg-plugin".equals(p.getArtifactId())));
        return new ReadinessRuleResult(
                id(),
                title(),
                ReadinessSeverity.WARNING,
                passed,
                passed ? "Signing plugin found in profiles." : "No signing plugin configured.",
                "Add maven-gpg-plugin in a release profile.");
    }
}

package io.github.crismag.maven.projectintelligence.readiness;

import io.github.crismag.maven.projectintelligence.readiness.rules.ChangelogExistsRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.DeveloperDeclaredRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.JavadocJarConfiguredRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.LicenseDeclaredRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.NoSnapshotVersionRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.ReadmeExistsRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.ScmDeclaredRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.SigningConfiguredRule;
import io.github.crismag.maven.projectintelligence.readiness.rules.SourceJarConfiguredRule;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.maven.project.MavenProject;

public class ReleaseReadinessChecker {
    private final List<ReadinessRule> rules;

    public ReleaseReadinessChecker() {
        this(List.of(
                new NoSnapshotVersionRule(),
                new LicenseDeclaredRule(),
                new ScmDeclaredRule(),
                new DeveloperDeclaredRule(),
                new ReadmeExistsRule(),
                new ChangelogExistsRule(),
                new SourceJarConfiguredRule(),
                new JavadocJarConfiguredRule(),
                new SigningConfiguredRule()));
    }

    public ReleaseReadinessChecker(List<ReadinessRule> rules) {
        this.rules = rules;
    }

    public List<ReadinessRuleResult> check(MavenProject project) {
        return rules.stream().map(rule -> rule.evaluate(project, project.getBasedir())).collect(Collectors.toList());
    }
}

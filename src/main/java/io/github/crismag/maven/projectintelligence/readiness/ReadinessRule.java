package io.github.crismag.maven.projectintelligence.readiness;

import java.io.File;
import org.apache.maven.project.MavenProject;

public interface ReadinessRule {
    String id();

    String title();

    ReadinessRuleResult evaluate(MavenProject project, File baseDir);
}

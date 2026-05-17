package io.github.crismag.maven.projectintelligence.readiness;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.readiness.rules.NoSnapshotVersionRule;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

class NoSnapshotVersionRuleTest {
    @Test
    void failsForSnapshotVersion() {
        MavenProject project = new MavenProject();
        project.setVersion("1.0.0-SNAPSHOT");

        assertThat(new NoSnapshotVersionRule().evaluate(project, null).passed()).isFalse();
    }
}

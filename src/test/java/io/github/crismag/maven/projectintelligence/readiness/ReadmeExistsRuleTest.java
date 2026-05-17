package io.github.crismag.maven.projectintelligence.readiness;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.readiness.rules.ReadmeExistsRule;
import java.io.File;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

class ReadmeExistsRuleTest {
    @Test
    void passesWhenReadmeExists() {
        assertThat(new ReadmeExistsRule().evaluate(new MavenProject(), new File(".")).passed()).isTrue();
    }
}

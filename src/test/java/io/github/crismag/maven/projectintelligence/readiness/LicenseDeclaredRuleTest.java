package io.github.crismag.maven.projectintelligence.readiness;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.readiness.rules.LicenseDeclaredRule;
import org.apache.maven.model.License;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

class LicenseDeclaredRuleTest {
    @Test
    void passesWhenLicenseExists() {
        MavenProject project = new MavenProject();
        project.getModel().addLicense(new License());

        assertThat(new LicenseDeclaredRule().evaluate(project, null).passed()).isTrue();
    }
}

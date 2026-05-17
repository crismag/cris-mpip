package io.github.crismag.maven.projectintelligence.readiness;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.readiness.rules.ScmDeclaredRule;
import org.apache.maven.model.Scm;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

class ScmDeclaredRuleTest {
    @Test
    void passesWhenScmConnectionPresent() {
        MavenProject project = new MavenProject();
        Scm scm = new Scm();
        scm.setConnection("scm:git:https://example.com/repo.git");
        project.getModel().setScm(scm);

        assertThat(new ScmDeclaredRule().evaluate(project, null).passed()).isTrue();
    }
}

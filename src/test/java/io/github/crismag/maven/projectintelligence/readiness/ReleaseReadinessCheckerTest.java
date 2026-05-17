package io.github.crismag.maven.projectintelligence.readiness;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.FileReader;
import java.nio.file.Path;
import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

class ReleaseReadinessCheckerTest {
    @Test
    void evaluatesAllDefaultRules() throws Exception {
        MavenProject project = loadProject("simple-project");

        assertThat(new ReleaseReadinessChecker().check(project)).hasSize(9);
    }

    private MavenProject loadProject(String fixture) throws Exception {
        Path path = Path.of("src/test/resources/fixtures", fixture, "pom.xml");
        Model model = new MavenXpp3Reader().read(new FileReader(path.toFile()));
        MavenProject project = new MavenProject(model);
        project.setFile(path.toFile());
        return project;
    }
}

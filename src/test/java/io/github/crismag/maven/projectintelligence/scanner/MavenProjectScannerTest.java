package io.github.crismag.maven.projectintelligence.scanner;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import java.io.FileReader;
import java.nio.file.Path;
import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

class MavenProjectScannerTest {
    @Test
    void scansBasicProjectInformation() throws Exception {
        MavenProject project = loadProject("simple-project");

        ProjectIntelligence intelligence = new MavenProjectScanner().scan(project, true, true, "test-version");

        assertThat(intelligence.coordinates().artifactId()).isEqualTo("simple-project");
        assertThat(intelligence.sourceTreeInfo().mainJavaFiles()).isGreaterThanOrEqualTo(0);
    }

    private MavenProject loadProject(String fixture) throws Exception {
        Path path = Path.of("src/test/resources/fixtures", fixture, "pom.xml");
        Model model = new MavenXpp3Reader().read(new FileReader(path.toFile()));
        MavenProject project = new MavenProject(model);
        project.setFile(path.toFile());
        return project;
    }
}

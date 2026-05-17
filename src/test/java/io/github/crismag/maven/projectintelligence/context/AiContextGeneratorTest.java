package io.github.crismag.maven.projectintelligence.context;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.model.ProjectCoordinates;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.SourceTreeInfo;
import io.github.crismag.maven.projectintelligence.model.TestInfo;
import java.util.List;
import org.junit.jupiter.api.Test;

class AiContextGeneratorTest {
    @Test
    void includesProjectCoordinates() {
        ProjectIntelligence intelligence = new ProjectIntelligence(
                new ProjectCoordinates("g", "a", "1.0.0"),
                "jar",
                null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                new SourceTreeInfo(0, 0, 0, 0),
                new TestInfo("JUnit", 0, true),
                List.of(),
                "now",
                "v");

        assertThat(new AiContextGenerator().generate(intelligence)).contains("g:a");
    }
}

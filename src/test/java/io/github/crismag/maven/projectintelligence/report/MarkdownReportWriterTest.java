package io.github.crismag.maven.projectintelligence.report;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.model.ProjectCoordinates;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.SourceTreeInfo;
import io.github.crismag.maven.projectintelligence.model.TestInfo;
import java.io.File;
import java.nio.file.Files;
import java.util.List;
import org.junit.jupiter.api.Test;

class MarkdownReportWriterTest {
    @Test
    void writesProjectSummaryMarkdown() throws Exception {
        File output = File.createTempFile("summary", ".md");
        output.deleteOnExit();
        ProjectIntelligence intelligence = new ProjectIntelligence(
                new ProjectCoordinates("g", "a", "1"),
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

        new MarkdownReportWriter().writeProjectSummary(output, intelligence);

        assertThat(Files.readString(output.toPath())).contains("# Project Summary");
    }
}

package io.github.crismag.maven.projectintelligence.report;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.nio.file.Files;
import java.util.Map;
import org.junit.jupiter.api.Test;

class JsonReportWriterTest {
    @Test
    void writesPrettyJson() throws Exception {
        File output = File.createTempFile("summary", ".json");
        output.deleteOnExit();

        new JsonReportWriter().write(output, Map.of("k", "v"));

        assertThat(Files.readString(output.toPath())).contains("\n").contains("\"k\"");
    }
}

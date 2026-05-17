package io.github.crismag.maven.projectintelligence.doctor;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import java.io.File;
import java.nio.file.Files;
import java.util.List;
import org.junit.jupiter.api.Test;

class DoctorSuggestionGeneratorTest {
    @Test
    void writesSuggestionsForFailedFindings() throws Exception {
        File outputDir = Files.createTempDirectory("doctor").toFile();
        outputDir.deleteOnExit();

        new DoctorSuggestionGenerator().generate(
                outputDir,
                List.of(new ReadinessFinding("id", "Rule", ReadinessSeverity.ERROR, false, "msg", "fix it")));

        String content = Files.readString(new File(outputDir, "doctor/fix-suggestions.md").toPath());
        assertThat(content).contains("fix it");
    }
}

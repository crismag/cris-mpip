package io.github.crismag.maven.projectintelligence.doctor;

import io.github.crismag.maven.projectintelligence.io.FileWriterService;
import io.github.crismag.maven.projectintelligence.io.OutputDirectoryManager;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import java.io.File;
import java.util.List;

public class DoctorSuggestionGenerator {
    private final OutputDirectoryManager outputDirectoryManager;
    private final FileWriterService fileWriterService;

    public DoctorSuggestionGenerator() {
        this(new OutputDirectoryManager(), new FileWriterService());
    }

    public DoctorSuggestionGenerator(OutputDirectoryManager outputDirectoryManager, FileWriterService fileWriterService) {
        this.outputDirectoryManager = outputDirectoryManager;
        this.fileWriterService = fileWriterService;
    }

    public void generate(File outputDirectory, List<ReadinessFinding> findings) {
        File dir = outputDirectoryManager.ensureSubDirectory(outputDirectory, "doctor");
        StringBuilder content = new StringBuilder("# Fix Suggestions\n\n## Suggested Fixes\n");
        findings.stream().filter(finding -> !finding.passed()).forEach(finding -> content.append("- ")
                .append(finding.title())
                .append(": ")
                .append(finding.suggestedFix())
                .append("\n"));
        fileWriterService.write(new File(dir, "fix-suggestions.md"), content.toString());
    }
}

package io.github.crismag.maven.projectintelligence.report;

import io.github.crismag.maven.projectintelligence.io.FileWriterService;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import java.io.File;
import java.util.List;

public class MarkdownReportWriter {
    private final FileWriterService fileWriterService;

    public MarkdownReportWriter() {
        this(new FileWriterService());
    }

    public MarkdownReportWriter(FileWriterService fileWriterService) {
        this.fileWriterService = fileWriterService;
    }

    public void writeProjectSummary(File file, ProjectIntelligence intelligence) {
        String content = "# Project Summary\n\n"
                + "## Summary\n"
                + "- Coordinates: " + intelligence.coordinates().groupId() + ":" + intelligence.coordinates().artifactId() + ":"
                + intelligence.coordinates().version() + "\n"
                + "- Packaging: " + intelligence.packaging() + "\n"
                + "- Modules: " + intelligence.modules().size() + "\n"
                + "- Dependencies: " + intelligence.dependencies().size() + "\n";
        fileWriterService.write(file, content);
    }

    public void writeReadiness(File file, List<ReadinessFinding> findings) {
        StringBuilder content = new StringBuilder("# Release Readiness\n\n## Findings\n");
        for (ReadinessFinding finding : findings) {
            content.append("- [")
                    .append(finding.passed() ? "x" : " ")
                    .append("] ")
                    .append(finding.title())
                    .append(" (")
                    .append(finding.severity())
                    .append("): ")
                    .append(finding.message())
                    .append("\n");
        }
        fileWriterService.write(file, content.toString());
    }

    public void writeEngineeringReport(File file, ProjectIntelligence intelligence, List<ReadinessFinding> findings) {
        StringBuilder content = new StringBuilder("# Engineering Intelligence Report\n\n## Summary\n");
        content.append("- Project: ")
                .append(intelligence.coordinates().artifactId())
                .append("\n- Version: ")
                .append(intelligence.coordinates().version())
                .append("\n- Modules: ")
                .append(intelligence.modules().size())
                .append("\n\n## Findings\n");
        for (ReadinessFinding finding : findings) {
            content.append("- ").append(finding.title()).append(": ").append(finding.message()).append("\n");
        }
        content.append("\n## Suggested Fixes\n");
        for (ReadinessFinding finding : findings) {
            if (!finding.passed()) {
                content.append("- ").append(finding.suggestedFix()).append("\n");
            }
        }
        fileWriterService.write(file, content.toString());
    }
}

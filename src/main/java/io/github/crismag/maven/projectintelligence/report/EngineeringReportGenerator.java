package io.github.crismag.maven.projectintelligence.report;

import io.github.crismag.maven.projectintelligence.io.OutputDirectoryManager;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import java.io.File;
import java.util.List;
import java.util.Map;

public class EngineeringReportGenerator {
    private final OutputDirectoryManager outputDirectoryManager;
    private final JsonReportWriter jsonReportWriter;
    private final MarkdownReportWriter markdownReportWriter;

    public EngineeringReportGenerator() {
        this(new OutputDirectoryManager(), new JsonReportWriter(), new MarkdownReportWriter());
    }

    public EngineeringReportGenerator(
            OutputDirectoryManager outputDirectoryManager,
            JsonReportWriter jsonReportWriter,
            MarkdownReportWriter markdownReportWriter) {
        this.outputDirectoryManager = outputDirectoryManager;
        this.jsonReportWriter = jsonReportWriter;
        this.markdownReportWriter = markdownReportWriter;
    }

    public void generate(File outputDirectory, ProjectIntelligence intelligence, List<ReadinessFinding> findings) {
        File dir = outputDirectoryManager.ensureSubDirectory(outputDirectory, "reports");
        markdownReportWriter.writeEngineeringReport(new File(dir, "engineering-intelligence-report.md"), intelligence, findings);
        jsonReportWriter.write(new File(dir, "engineering-intelligence-report.json"), Map.of("project", intelligence, "findings", findings));
    }
}

package io.github.crismag.maven.projectintelligence.plugin;

import io.github.crismag.maven.projectintelligence.context.PromptPackGenerator;
import io.github.crismag.maven.projectintelligence.doctor.DoctorSuggestionGenerator;
import io.github.crismag.maven.projectintelligence.io.OutputDirectoryManager;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import io.github.crismag.maven.projectintelligence.readiness.ReadinessRuleResult;
import io.github.crismag.maven.projectintelligence.readiness.ReleaseReadinessChecker;
import io.github.crismag.maven.projectintelligence.report.EngineeringReportGenerator;
import io.github.crismag.maven.projectintelligence.report.JsonReportWriter;
import io.github.crismag.maven.projectintelligence.report.MarkdownReportWriter;
import io.github.crismag.maven.projectintelligence.scanner.MavenProjectScanner;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

abstract class BaseProjectIntelligenceMojo extends AbstractMojo {
    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    protected MavenProject project;

    @Parameter(defaultValue = "${project.build.directory}/project-intelligence", property = "projectIntelligence.outputDirectory")
    protected File outputDirectory;

    @Parameter(defaultValue = "true", property = "projectIntelligence.includeTests")
    protected boolean includeTests;

    @Parameter(defaultValue = "true", property = "projectIntelligence.includeDependencyDetails")
    protected boolean includeDependencyDetails;

    @Parameter(defaultValue = "false", property = "projectIntelligence.failOnReleaseReadinessError")
    protected boolean failOnReleaseReadinessError;

    @Parameter(defaultValue = "true", property = "projectIntelligence.markdownEnabled")
    protected boolean markdownEnabled;

    @Parameter(defaultValue = "true", property = "projectIntelligence.jsonEnabled")
    protected boolean jsonEnabled;

    protected final OutputDirectoryManager outputDirectoryManager = new OutputDirectoryManager();
    protected final MarkdownReportWriter markdownReportWriter = new MarkdownReportWriter();
    protected final JsonReportWriter jsonReportWriter = new JsonReportWriter();
    protected final MavenProjectScanner scanner = new MavenProjectScanner();
    protected final PromptPackGenerator promptPackGenerator = new PromptPackGenerator();
    protected final ReleaseReadinessChecker releaseReadinessChecker = new ReleaseReadinessChecker();
    protected final EngineeringReportGenerator engineeringReportGenerator = new EngineeringReportGenerator();
    protected final DoctorSuggestionGenerator doctorSuggestionGenerator = new DoctorSuggestionGenerator();

    protected ProjectIntelligence scanProject() {
        return scanner.scan(project, includeTests, includeDependencyDetails, getClass().getPackage().getImplementationVersion());
    }

    protected List<ReadinessFinding> evaluateReadiness() {
        return releaseReadinessChecker.check(project).stream().map(this::toFinding).collect(Collectors.toList());
    }

    protected ReadinessFinding toFinding(ReadinessRuleResult result) {
        return new ReadinessFinding(
                result.ruleId(),
                result.title(),
                result.severity(),
                result.passed(),
                result.message(),
                result.suggestedFix());
    }

    protected Map<String, Object> readinessPayload(List<ReadinessFinding> findings) {
        boolean passed = findings.stream().allMatch(ReadinessFinding::passed);
        return Map.of("project", project.getArtifactId(), "passed", passed, "findings", findings);
    }
}

package io.github.crismag.maven.projectintelligence.plugin;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import io.github.crismag.maven.projectintelligence.model.ReadinessSeverity;
import org.apache.maven.plugin.MojoFailureException;
import java.io.File;
import java.util.List;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;

@Mojo(name = "release-check", defaultPhase = LifecyclePhase.NONE, threadSafe = true)
public class ReleaseCheckMojo extends BaseProjectIntelligenceMojo {
    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        try {
        getLog().info("Starting project-intelligence:release-check");
        List<ReadinessFinding> findings = evaluateReadiness();
        File dir = outputDirectoryManager.ensureSubDirectory(outputDirectory, "readiness");
        if (markdownEnabled) {
            markdownReportWriter.writeReadiness(new File(dir, "release-readiness.md"), findings);
        }
        if (jsonEnabled) {
            jsonReportWriter.write(new File(dir, "release-readiness.json"), readinessPayload(findings));
        }
        if (failOnReleaseReadinessError && findings.stream().anyMatch(f -> !f.passed() && f.severity() == ReadinessSeverity.ERROR)) {
            throw new MojoFailureException("Release readiness check failed with ERROR findings.");
        }
        getLog().info("Completed project-intelligence:release-check");
        } catch (IllegalStateException ex) {
            throw new MojoExecutionException("Failed to execute release-check goal", ex);
        }
    }
}

package io.github.crismag.maven.projectintelligence.plugin;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import java.io.File;
import java.util.List;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;

@Mojo(name = "report", defaultPhase = LifecyclePhase.NONE, threadSafe = true)
public class ReportMojo extends BaseProjectIntelligenceMojo {
    @Override
    public void execute() throws MojoExecutionException {
        try {
        getLog().info("Starting project-intelligence:report");
        ProjectIntelligence intelligence = scanProject();
        List<ReadinessFinding> findings = evaluateReadiness();
        engineeringReportGenerator.generate(outputDirectory, intelligence, findings);
        getLog().info("Completed project-intelligence:report");
        } catch (IllegalStateException ex) {
            throw new MojoExecutionException("Failed to execute report goal", ex);
        }
    }
}

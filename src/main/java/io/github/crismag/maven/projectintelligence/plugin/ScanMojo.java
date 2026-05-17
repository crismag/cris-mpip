package io.github.crismag.maven.projectintelligence.plugin;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import java.io.File;
import java.util.List;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;

@Mojo(name = "scan", defaultPhase = LifecyclePhase.NONE, threadSafe = true)
public class ScanMojo extends BaseProjectIntelligenceMojo {
    @Override
    public void execute() throws MojoExecutionException {
        try {
        getLog().info("Starting project-intelligence:scan");
        ProjectIntelligence intelligence = scanProject();
        File dir = outputDirectoryManager.ensureSubDirectory(outputDirectory, "project");
        if (markdownEnabled) {
            markdownReportWriter.writeProjectSummary(new File(dir, "project-summary.md"), intelligence);
        }
        if (jsonEnabled) {
            jsonReportWriter.write(new File(dir, "project-summary.json"), intelligence);
        }
        getLog().info("Completed project-intelligence:scan");
        } catch (IllegalStateException ex) {
            throw new MojoExecutionException("Failed to execute scan goal", ex);
        }
    }
}

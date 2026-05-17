package io.github.crismag.maven.projectintelligence.plugin;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.model.ReadinessFinding;
import java.io.File;
import java.util.List;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;

@Mojo(name = "doctor", defaultPhase = LifecyclePhase.NONE, threadSafe = true)
public class DoctorMojo extends BaseProjectIntelligenceMojo {
    @Override
    public void execute() throws MojoExecutionException {
        try {
        getLog().info("Starting project-intelligence:doctor");
        doctorSuggestionGenerator.generate(outputDirectory, evaluateReadiness());
        getLog().info("Completed project-intelligence:doctor");
        } catch (IllegalStateException ex) {
            throw new MojoExecutionException("Failed to execute doctor goal", ex);
        }
    }
}

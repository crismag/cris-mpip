package io.github.crismag.maven.projectintelligence.scanner;

import io.github.crismag.maven.projectintelligence.model.ModuleInfo;
import io.github.crismag.maven.projectintelligence.model.ProjectCoordinates;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import io.github.crismag.maven.projectintelligence.util.StringSanitizer;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.maven.project.MavenProject;

public class MavenProjectScanner {
    private final DependencyScanner dependencyScanner;
    private final PluginScanner pluginScanner;
    private final ProfileScanner profileScanner;
    private final SourceTreeScanner sourceTreeScanner;
    private final TestScanner testScanner;

    public MavenProjectScanner() {
        this(new DependencyScanner(), new PluginScanner(), new ProfileScanner(), new SourceTreeScanner(), new TestScanner());
    }

    public MavenProjectScanner(
            DependencyScanner dependencyScanner,
            PluginScanner pluginScanner,
            ProfileScanner profileScanner,
            SourceTreeScanner sourceTreeScanner,
            TestScanner testScanner) {
        this.dependencyScanner = dependencyScanner;
        this.pluginScanner = pluginScanner;
        this.profileScanner = profileScanner;
        this.sourceTreeScanner = sourceTreeScanner;
        this.testScanner = testScanner;
    }

    public ProjectIntelligence scan(MavenProject project, boolean includeTests, boolean includeDependencyDetails, String pluginVersion) {
        List<ModuleInfo> modules = project.getModules() == null
                ? Collections.emptyList()
                : project.getModules().stream().map(module -> new ModuleInfo(module, module)).collect(Collectors.toList());

        ProjectCoordinates parent = project.getParent() == null
                ? null
                : new ProjectCoordinates(
                        project.getParent().getGroupId(),
                        project.getParent().getArtifactId(),
                        project.getParent().getVersion());

        return new ProjectIntelligence(
                new ProjectCoordinates(project.getGroupId(), project.getArtifactId(), project.getVersion()),
                StringSanitizer.safe(project.getPackaging(), "jar"),
                parent,
                modules,
                dependencyScanner.scan(project, includeDependencyDetails),
                pluginScanner.scan(project),
                profileScanner.scan(project),
                sourceTreeScanner.scan(project.getBasedir(), includeTests),
                testScanner.scan(project.getBasedir(), includeTests),
                Collections.emptyList(),
                Instant.now().toString(),
                StringSanitizer.safe(pluginVersion, "unknown"));
    }
}

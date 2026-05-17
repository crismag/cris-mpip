package io.github.crismag.maven.projectintelligence.scanner;

import io.github.crismag.maven.projectintelligence.model.PluginInfo;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.maven.model.Plugin;
import org.apache.maven.project.MavenProject;

public class PluginScanner {
    public List<PluginInfo> scan(MavenProject project) {
        if (project.getBuild() == null || project.getBuild().getPlugins() == null) {
            return Collections.emptyList();
        }
        return project.getBuild().getPlugins().stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    private PluginInfo map(Plugin plugin) {
        return new PluginInfo(plugin.getGroupId(), plugin.getArtifactId(), plugin.getVersion());
    }
}

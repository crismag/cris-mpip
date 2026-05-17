package io.github.crismag.maven.projectintelligence.model;

import java.util.List;

public record ProjectIntelligence(
        ProjectCoordinates coordinates,
        String packaging,
        ProjectCoordinates parent,
        List<ModuleInfo> modules,
        List<DependencyInfo> dependencies,
        List<PluginInfo> plugins,
        List<ProfileInfo> profiles,
        SourceTreeInfo sourceTreeInfo,
        TestInfo testInfo,
        List<ReadinessFinding> releaseReadinessFindings,
        String generatedTimestamp,
        String pluginVersion) {
}

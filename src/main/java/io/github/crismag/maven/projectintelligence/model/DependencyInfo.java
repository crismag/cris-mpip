package io.github.crismag.maven.projectintelligence.model;

public record DependencyInfo(
        String groupId,
        String artifactId,
        String version,
        String scope,
        String type,
        boolean optional) {
}

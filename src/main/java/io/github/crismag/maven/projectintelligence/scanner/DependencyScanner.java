package io.github.crismag.maven.projectintelligence.scanner;

import io.github.crismag.maven.projectintelligence.model.DependencyInfo;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.maven.model.Dependency;
import org.apache.maven.project.MavenProject;

public class DependencyScanner {
    public List<DependencyInfo> scan(MavenProject project, boolean includeDetails) {
        return project.getDependencies().stream().map(dep -> map(dep, includeDetails)).collect(Collectors.toList());
    }

    private DependencyInfo map(Dependency dep, boolean includeDetails) {
        if (!includeDetails) {
            return new DependencyInfo(dep.getGroupId(), dep.getArtifactId(), dep.getVersion(), null, null, false);
        }
        return new DependencyInfo(
                dep.getGroupId(),
                dep.getArtifactId(),
                dep.getVersion(),
                dep.getScope(),
                dep.getType(),
                Boolean.TRUE.equals(dep.isOptional()));
    }
}

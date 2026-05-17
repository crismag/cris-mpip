package io.github.crismag.maven.projectintelligence.scanner;

import io.github.crismag.maven.projectintelligence.model.ProfileInfo;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.maven.model.Profile;
import org.apache.maven.project.MavenProject;

public class ProfileScanner {
    public List<ProfileInfo> scan(MavenProject project) {
        return project.getModel().getProfiles().stream().map(this::map).collect(Collectors.toList());
    }

    private ProfileInfo map(Profile profile) {
        boolean activeByDefault = profile.getActivation() != null && profile.getActivation().isActiveByDefault();
        return new ProfileInfo(profile.getId(), activeByDefault);
    }
}

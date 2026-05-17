package io.github.crismag.maven.projectintelligence.context;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;

public class AiContextGenerator {
    public String generate(ProjectIntelligence intelligence) {
        return "# AI_CONTEXT\n\n"
                + "Project: " + intelligence.coordinates().groupId() + ":" + intelligence.coordinates().artifactId() + "\n"
                + "Version: " + intelligence.coordinates().version() + "\n"
                + "Packaging: " + intelligence.packaging() + "\n";
    }
}

package io.github.crismag.maven.projectintelligence.context;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;

public class ReleaseContextGenerator {
    public String generate(ProjectIntelligence intelligence) {
        return "# RELEASE_CONTEXT\n\n"
                + "Findings: " + intelligence.releaseReadinessFindings().size() + "\n"
                + "Timestamp: " + intelligence.generatedTimestamp() + "\n";
    }
}

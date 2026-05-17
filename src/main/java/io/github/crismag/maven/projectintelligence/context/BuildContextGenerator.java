package io.github.crismag.maven.projectintelligence.context;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;

public class BuildContextGenerator {
    public String generate(ProjectIntelligence intelligence) {
        return "# BUILD_CONTEXT\n\n"
                + "Modules: " + intelligence.modules().size() + "\n"
                + "Dependencies: " + intelligence.dependencies().size() + "\n";
    }
}

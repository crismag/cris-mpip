package io.github.crismag.maven.projectintelligence.context;

import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;

public class TestContextGenerator {
    public String generate(ProjectIntelligence intelligence) {
        return "# TEST_CONTEXT\n\n"
                + "Tests Included: " + intelligence.testInfo().included() + "\n"
                + "Discovered Tests: " + intelligence.testInfo().testCount() + "\n";
    }
}

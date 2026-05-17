package io.github.crismag.maven.projectintelligence.model;

public record ReportSummary(int totalFindings, int errors, int warnings, int infos, boolean passed) {
}

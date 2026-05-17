package io.github.crismag.maven.projectintelligence.scanner;

import io.github.crismag.maven.projectintelligence.model.SourceTreeInfo;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class SourceTreeScanner {
    public SourceTreeInfo scan(File baseDir, boolean includeTests) {
        long mainJava = countFiles(new File(baseDir, "src/main/java"), ".java");
        long testJava = includeTests ? countFiles(new File(baseDir, "src/test/java"), ".java") : 0;
        long mainResources = countAllFiles(new File(baseDir, "src/main/resources"));
        long testResources = includeTests ? countAllFiles(new File(baseDir, "src/test/resources")) : 0;
        return new SourceTreeInfo(mainJava, testJava, mainResources, testResources);
    }

    private long countFiles(File dir, String suffix) {
        if (!dir.exists()) {
            return 0;
        }
        try {
            return Files.walk(dir.toPath())
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(suffix))
                    .count();
        } catch (IOException ex) {
            throw new IllegalStateException("Could not scan source tree: " + dir.getAbsolutePath(), ex);
        }
    }

    private long countAllFiles(File dir) {
        if (!dir.exists()) {
            return 0;
        }
        try {
            return Files.walk(dir.toPath()).filter(Files::isRegularFile).count();
        } catch (IOException ex) {
            throw new IllegalStateException("Could not scan resources: " + dir.getAbsolutePath(), ex);
        }
    }
}

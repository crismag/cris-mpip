package io.github.crismag.maven.projectintelligence.scanner;

import io.github.crismag.maven.projectintelligence.model.TestInfo;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class TestScanner {
    public TestInfo scan(File baseDir, boolean includeTests) {
        if (!includeTests) {
            return new TestInfo("JUnit", 0, false);
        }

        File testDir = new File(baseDir, "src/test/java");
        long count = 0;
        if (testDir.exists()) {
            try {
                count = Files.walk(testDir.toPath())
                        .filter(Files::isRegularFile)
                        .filter(path -> path.getFileName().toString().endsWith("Test.java"))
                        .count();
            } catch (IOException ex) {
                throw new IllegalStateException("Could not scan tests under " + testDir.getAbsolutePath(), ex);
            }
        }

        return new TestInfo("JUnit", count, true);
    }
}

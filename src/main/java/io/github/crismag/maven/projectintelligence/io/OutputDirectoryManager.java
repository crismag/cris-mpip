package io.github.crismag.maven.projectintelligence.io;

import java.io.File;

public class OutputDirectoryManager {
    public File ensureSubDirectory(File baseOutputDirectory, String relativePath) {
        File dir = new File(baseOutputDirectory, relativePath);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IllegalStateException("Could not create output directory: " + dir.getAbsolutePath());
        }
        return dir;
    }
}

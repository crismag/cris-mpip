package io.github.crismag.maven.projectintelligence.io;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class FileWriterService {
    public void write(File file, String content) {
        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists() && !parent.mkdirs()) {
                throw new IOException("Could not create parent directory for file: " + file.getAbsolutePath());
            }
            Files.writeString(file.toPath(), content, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to write file: " + file.getAbsolutePath(), ex);
        }
    }
}

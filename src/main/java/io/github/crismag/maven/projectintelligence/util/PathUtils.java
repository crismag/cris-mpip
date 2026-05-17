package io.github.crismag.maven.projectintelligence.util;

import java.nio.file.Path;

public final class PathUtils {
    private PathUtils() {
    }

    public static String relativize(Path base, Path child) {
        try {
            return base.toAbsolutePath().normalize().relativize(child.toAbsolutePath().normalize()).toString();
        } catch (IllegalArgumentException ex) {
            return child.toAbsolutePath().normalize().toString();
        }
    }
}

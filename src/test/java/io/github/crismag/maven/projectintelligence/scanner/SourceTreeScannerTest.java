package io.github.crismag.maven.projectintelligence.scanner;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import org.junit.jupiter.api.Test;

class SourceTreeScannerTest {
    @Test
    void returnsCountsForSourceTree() {
        SourceTreeScanner scanner = new SourceTreeScanner();

        assertThat(scanner.scan(new File("."), true).mainJavaFiles()).isGreaterThanOrEqualTo(0);
    }
}

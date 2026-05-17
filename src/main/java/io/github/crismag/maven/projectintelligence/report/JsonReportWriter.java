package io.github.crismag.maven.projectintelligence.report;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import io.github.crismag.maven.projectintelligence.io.FileWriterService;
import java.io.File;

public class JsonReportWriter {
    private final ObjectMapper objectMapper;
    private final FileWriterService fileWriterService;

    public JsonReportWriter() {
        this(new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT), new FileWriterService());
    }

    public JsonReportWriter(ObjectMapper objectMapper, FileWriterService fileWriterService) {
        this.objectMapper = objectMapper;
        this.fileWriterService = fileWriterService;
    }

    public void write(File file, Object payload) {
        try {
            fileWriterService.write(file, objectMapper.writeValueAsString(payload));
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to write json report to " + file.getAbsolutePath(), ex);
        }
    }
}

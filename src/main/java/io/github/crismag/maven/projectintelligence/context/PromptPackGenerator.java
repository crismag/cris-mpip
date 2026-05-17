package io.github.crismag.maven.projectintelligence.context;

import io.github.crismag.maven.projectintelligence.io.FileWriterService;
import io.github.crismag.maven.projectintelligence.io.OutputDirectoryManager;
import io.github.crismag.maven.projectintelligence.model.ProjectIntelligence;
import java.io.File;

public class PromptPackGenerator {
    private final AiContextGenerator aiContextGenerator;
    private final BuildContextGenerator buildContextGenerator;
    private final TestContextGenerator testContextGenerator;
    private final ReleaseContextGenerator releaseContextGenerator;
    private final OutputDirectoryManager outputDirectoryManager;
    private final FileWriterService fileWriterService;

    public PromptPackGenerator() {
        this(
                new AiContextGenerator(),
                new BuildContextGenerator(),
                new TestContextGenerator(),
                new ReleaseContextGenerator(),
                new OutputDirectoryManager(),
                new FileWriterService());
    }

    public PromptPackGenerator(
            AiContextGenerator aiContextGenerator,
            BuildContextGenerator buildContextGenerator,
            TestContextGenerator testContextGenerator,
            ReleaseContextGenerator releaseContextGenerator,
            OutputDirectoryManager outputDirectoryManager,
            FileWriterService fileWriterService) {
        this.aiContextGenerator = aiContextGenerator;
        this.buildContextGenerator = buildContextGenerator;
        this.testContextGenerator = testContextGenerator;
        this.releaseContextGenerator = releaseContextGenerator;
        this.outputDirectoryManager = outputDirectoryManager;
        this.fileWriterService = fileWriterService;
    }

    public void generate(ProjectIntelligence intelligence, File outputDirectory) {
        File dir = outputDirectoryManager.ensureSubDirectory(outputDirectory, "ai-context");
        fileWriterService.write(new File(dir, "AI_CONTEXT.md"), aiContextGenerator.generate(intelligence));
        fileWriterService.write(new File(dir, "BUILD_CONTEXT.md"), buildContextGenerator.generate(intelligence));
        fileWriterService.write(new File(dir, "TEST_CONTEXT.md"), testContextGenerator.generate(intelligence));
        fileWriterService.write(new File(dir, "RELEASE_CONTEXT.md"), releaseContextGenerator.generate(intelligence));
    }
}

package com.careerpath.demp.imports;

import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * Runs the import at startup, but only when app.data-import.enabled=true.
 * Normal startups never import anything.
 */
@Component
@ConditionalOnProperty(name = "app.data-import.enabled", havingValue = "true")
public class CsvImportRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(CsvImportRunner.class);

    private final CsvImportService importService;
    private final String directory;

    public CsvImportRunner(CsvImportService importService,
            @Value("${app.data-import.directory:./data/csv}") String directory) {
        this.importService = importService;
        this.directory = directory;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Path dir = Path.of(directory);
        log.info("Starting CSV import from {}", dir.toAbsolutePath());

        ImportReport report = importService.run(dir);

        log.info("\n{}", report);
        Path reportFile = dir.resolve("import-report.txt");
        try {
            report.writeTo(reportFile);
            log.info("Report written to {}", reportFile.toAbsolutePath());
        } catch (java.io.IOException e) {
            log.warn("Could not write {}: {}", reportFile.toAbsolutePath(), e.getMessage());
        }
    }
}

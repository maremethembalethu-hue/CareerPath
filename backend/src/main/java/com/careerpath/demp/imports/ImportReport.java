package com.careerpath.demp.imports;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/** What happened to each CSV file: rows imported, rows that failed and why. */
public class ImportReport {

    private static final int MAX_SAMPLES = 10;

    private final List<FileResult> files = new ArrayList<>();

    void add(FileResult result) {
        files.add(result);
    }

    public List<FileResult> getFiles() {
        return files;
    }

    public int totalRowsRead() {
        return files.stream().mapToInt(FileResult::getRowsRead).sum();
    }

    public int totalInserted() {
        return files.stream().mapToInt(FileResult::getInserted).sum();
    }

    public int totalFailed() {
        return files.stream().mapToInt(FileResult::getFailed).sum();
    }

    public void writeTo(Path file) throws IOException {
        Files.writeString(file, toString());
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("CSV IMPORT REPORT\n");
        for (FileResult file : files) {
            text.append("\n").append(file.getFileName()).append(": ");
            if (file.getSkippedReason() != null) {
                text.append("SKIPPED - ").append(file.getSkippedReason()).append("\n");
                continue;
            }
            text.append(file.getInserted()).append(" of ").append(file.getRowsRead()).append(" rows imported");
            if (file.getFailed() > 0) {
                text.append(", ").append(file.getFailed()).append(" failed");
            }
            text.append("\n");
            if (!file.getUnmappedColumns().isEmpty()) {
                text.append("  columns not stored (no matching field): ")
                        .append(String.join(", ", file.getUnmappedColumns())).append("\n");
            }
            file.getErrors().forEach(e -> text.append("  ERROR ").append(e).append("\n"));
            file.getWarnings().forEach(w -> text.append("  warning ").append(w).append("\n"));
            if (file.getWarningCount() > file.getWarnings().size()) {
                text.append("  ... ").append(file.getWarningCount()).append(" warnings in total\n");
            }
        }
        text.append("\nTOTAL: ").append(totalInserted()).append(" of ").append(totalRowsRead())
                .append(" rows imported, ").append(totalFailed()).append(" failed\n");
        return text.toString();
    }

    public static class FileResult {

        private final String fileName;
        private int rowsRead;
        private int inserted;
        private int failed;
        private int warningCount;
        private String skippedReason;
        private final List<String> errors = new ArrayList<>();
        private final List<String> warnings = new ArrayList<>();
        private Set<String> unmappedColumns = new TreeSet<>();

        FileResult(String fileName) {
            this.fileName = fileName;
        }

        static FileResult skipped(String fileName, String reason) {
            FileResult result = new FileResult(fileName);
            result.skip(reason);
            return result;
        }

        void skip(String reason) {
            this.skippedReason = reason;
        }

        void setRowsRead(int rowsRead) {
            this.rowsRead = rowsRead;
        }

        void addInserted() {
            inserted++;
        }

        void fail(int rowNumber, String message) {
            failed++;
            if (errors.size() < MAX_SAMPLES) {
                errors.add("row " + rowNumber + ": " + message);
            }
        }

        void warn(String message) {
            warningCount++;
            if (warnings.size() < MAX_SAMPLES) {
                warnings.add(message);
            }
        }

        void setUnmappedColumns(Set<String> columns) {
            this.unmappedColumns = columns;
        }

        public String getFileName() {
            return fileName;
        }

        public int getRowsRead() {
            return rowsRead;
        }

        public int getInserted() {
            return inserted;
        }

        public int getFailed() {
            return failed;
        }

        public int getWarningCount() {
            return warningCount;
        }

        public String getSkippedReason() {
            return skippedReason;
        }

        public List<String> getErrors() {
            return errors;
        }

        public List<String> getWarnings() {
            return warnings;
        }

        public Set<String> getUnmappedColumns() {
            return unmappedColumns;
        }
    }
}

package com.careerpath.demp.imports;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

/** Reads a CSV file into rows. Handles quoted commas, blank cells and a UTF-8 BOM. */
final class CsvFileReader {

    private CsvFileReader() {
    }

    static List<CsvRow> read(Path file) throws IOException {
        try {
            return read(file, StandardCharsets.UTF_8);
        } catch (IOException | RuntimeException e) {
            // Files saved by Excel are sometimes not UTF-8, so try once more
            return read(file, Charset.forName("windows-1252"));
        }
    }

    private static List<CsvRow> read(Path file, Charset charset) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .setIgnoreEmptyLines(true)
                .setTrim(true)
                .build();

        try (Reader reader = Files.newBufferedReader(file, charset);
                CSVParser parser = format.parse(reader)) {

            List<String> headers = parser.getHeaderNames().stream()
                    .map(CsvFileReader::normaliseHeader)
                    .toList();

            List<CsvRow> rows = new ArrayList<>();
            for (CSVRecord record : parser) {
                Map<String, String> values = new LinkedHashMap<>();
                for (int i = 0; i < headers.size() && i < record.size(); i++) {
                    String value = record.get(i);
                    values.put(headers.get(i), (value == null || value.isBlank()) ? null : value.trim());
                }
                rows.add(new CsvRow((int) record.getRecordNumber(), values));
            }
            return rows;
        }
    }

    // " Institution Name" -> "institution_name"
    static String normaliseHeader(String header) {
        String cleaned = header.replace("\uFEFF", "").trim().toLowerCase(Locale.ROOT);
        return cleaned.replaceAll("[^a-z0-9]+", "_").replaceAll("^_+|_+$", "");
    }
}

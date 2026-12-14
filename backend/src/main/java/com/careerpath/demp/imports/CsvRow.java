package com.careerpath.demp.imports;

import java.util.Map;

/** One data row of a CSV file. Column names are lower snake_case, blank cells are null. */
public record CsvRow(int number, Map<String, String> values) {

    public String get(String column) {
        return values.get(column);
    }
}

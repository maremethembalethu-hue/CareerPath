package com.careerpath.demp.imports;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.BeansException;
import org.springframework.core.convert.support.DefaultConversionService;

import com.careerpath.demp.imports.ImportReport.FileResult;

/**
 * Copies CSV cells into entity fields by name: "institution_name" goes to
 * setInstitutionName(). Text is converted to numbers, booleans and dates.
 */
final class RowPopulator {

    private static final DefaultConversionService CONVERSION = new DefaultConversionService();

    static {
        CONVERSION.addConverter(String.class, LocalDate.class, text -> LocalDate.parse(text.trim()));
        // ApplicationPeriodEntity.dateIso is a java.util.Date
        CONVERSION.addConverter(String.class, Date.class, text -> Date.from(
                LocalDate.parse(text.trim()).atStartOfDay(ZoneId.systemDefault()).toInstant()));
        // "30" and "30.0" both become 30
        CONVERSION.addConverter(String.class, Integer.class, text -> new BigDecimal(text.trim()).intValueExact());
    }

    private RowPopulator() {
    }

    static void populate(Object entity, CsvRow row, Set<String> handledColumns,
            Map<String, String> renames, Set<String> unmappedColumns, FileResult result) {

        BeanWrapperImpl wrapper = new BeanWrapperImpl(entity);
        wrapper.setConversionService(CONVERSION);

        for (Map.Entry<String, String> cell : row.values().entrySet()) {
            String column = renames.getOrDefault(cell.getKey(), cell.getKey());
            if (handledColumns.contains(cell.getKey()) || cell.getValue() == null) {
                continue;
            }

            // The CSV "id" is kept as sourceRecordId when the entity has that field
            String property = column.equals("id") ? "sourceRecordId" : toCamelCase(column);

            if (!wrapper.isWritableProperty(property)) {
                if (!column.equals("id")) {
                    unmappedColumns.add(column);
                }
                continue;
            }
            try {
                wrapper.setPropertyValue(property, cell.getValue());
            } catch (BeansException e) {
                // One bad cell should not lose the whole row: leave the field empty and report it
                result.warn("row " + row.number() + ": '" + cell.getValue() + "' could not be stored in "
                        + property);
            }
        }
    }

    static void set(Object entity, String property, Object value) {
        BeanWrapper wrapper = new BeanWrapperImpl(entity);
        if (!wrapper.isWritableProperty(property)) {
            throw new IllegalStateException(
                    entity.getClass().getSimpleName() + " has no '" + property + "' field");
        }
        wrapper.setPropertyValue(property, value);
    }

    static Object get(Object entity, String property) {
        return new BeanWrapperImpl(entity).getPropertyValue(property);
    }

    static boolean hasWritableProperty(Class<?> type, String property) {
        var descriptor = BeanUtils.getPropertyDescriptor(type, property);
        return descriptor != null && descriptor.getWriteMethod() != null;
    }

    static String toCamelCase(String snake) {
        StringBuilder result = new StringBuilder();
        boolean upperNext = false;
        for (char c : snake.toCharArray()) {
            if (c == '_') {
                upperNext = true;
            } else {
                result.append(upperNext ? Character.toUpperCase(c) : c);
                upperNext = false;
            }
        }
        return result.toString();
    }
}

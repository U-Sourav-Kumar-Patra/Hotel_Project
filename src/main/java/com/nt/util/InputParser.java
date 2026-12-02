package com.nt.util;

import com.nt.enums.CustomerType;
import com.nt.exceptions.InvalidInputException;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class InputParser {

    public record ParsedInput(CustomerType customerType, List<DayOfWeek> days) { }

    // e.g. "18 MAY 2021(WED)"
    private static final Pattern DATE_PATTERN =
            Pattern.compile("^(\\d{1,2}\\s+[A-Za-z]{3}\\s+\\d{4})\\s*\\(\\s*([A-Za-z]{3})\\s*\\)$");

    private static final DateTimeFormatter DATE_FORMAT = new DateTimeFormatterBuilder()
            .parseCaseInsensitive().appendPattern("d MMM yyyy").toFormatter(Locale.ENGLISH);

    public ParsedInput parse(String input) {
        if (input == null || input.isBlank()) {
            throw new InvalidInputException("Input must not be empty");
        }
        String[] parts = input.split(",");
        if (parts.length < 2) {
            throw new InvalidInputException("Provide customer type and at least one date");
        }

        CustomerType type = CustomerType.from(parts[0]);
        List<DayOfWeek> days = new ArrayList<>();

        for (int i = 1; i < parts.length; i++) {
            String token = parts[i].trim();
            Matcher m = DATE_PATTERN.matcher(token);
            if (!m.matches()) {
                throw new InvalidInputException("Invalid date format: '" + token
                        + "'. Expected e.g. 18 MAY 2021(WED)");
            }
            validateDate(m.group(1));
            days.add(toDayOfWeek(m.group(2)));   // trust the bracket label, as the task examples do
        }
        return new ParsedInput(type, days);
    }

    private void validateDate(String text) {
        try {
            LocalDate.parse(text.trim().replaceAll("\\s+", " "), DATE_FORMAT);
        } catch (Exception e) {
            throw new InvalidInputException("Invalid date: '" + text + "'");
        }
    }

    private DayOfWeek toDayOfWeek(String abbr) {
        String a = abbr.toUpperCase();
        return Arrays.stream(DayOfWeek.values())
                .filter(d -> d.name().startsWith(a))
                .findFirst()
                .orElseThrow(() -> new InvalidInputException("Invalid day: '" + abbr + "'"));
    }
}
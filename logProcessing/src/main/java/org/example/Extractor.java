package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Extractor {
    // Pattern to extract the method name
    private static final Pattern METHOD_NAME_PATTERN = Pattern.compile("method='(\\w+)'");
    // Pattern to extract the duration
    private static final Pattern DURATION_PATTERN = Pattern.compile("duration='(\\d+)'");

    /**
     * Extracts the method name from a log entry.
     * @param logEntry The log entry string.
     * @return The extracted method name or null if not found.
     */
    public String getMethodName(String logEntry) {
        Matcher matcher = METHOD_NAME_PATTERN.matcher(logEntry);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null; // return null if method name is not found
    }

    /**
     * Extracts the duration from a log entry.
     * @param logEntry The log entry string.
     * @return The extracted duration as an integer or -1 if not found.
     */
    public int getTimeDuration(String logEntry) {
        Matcher matcher = DURATION_PATTERN.matcher(logEntry);
        if (matcher.find()) {
            try {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e) {
                System.out.println("Invalid duration format: " + matcher.group(1));
            }
        }
        return 0; // return -1 if duration is not found or invalid
    }
}
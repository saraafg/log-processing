package org.example;

import java.util.stream.Stream;

// SummaryAction.java
import java.util.function.Consumer;
import java.util.stream.Stream;

import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;



import java.util.*;
import java.util.stream.Stream;

class SummaryAction implements Action {
    private final Map<String, SummaryData> summaryDataMap = new HashMap<>();

    @Override
    public void execute(Stream<String> lines, Extractor extractor) {
        lines.forEach(line -> {
            String method = extractor.getMethodName(line);
            Integer duration = extractor.getTimeDuration(line);

            if (method != null && duration != null && duration >= 0) { // Skip if duration is null or invalid
                summaryDataMap.computeIfAbsent(method, k -> new SummaryData())
                        .update(duration);
            }
        });
    }

    @Override
    public String getResult() {
        StringBuilder result = new StringBuilder("Summary:\n");
        summaryDataMap.forEach((method, data) -> {
            result.append(String.format("Method: %s, Min: %d, Max: %d, Count: %d, Average: %.2f\n",
                    method, data.min, data.max, data.count, data.getAverage()));
        });
        return result.toString();
    }

    static class SummaryData {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int count = 0;
        int totalDuration = 0;

        void update(int duration) {
            min = Math.min(min, duration);
            max = Math.max(max, duration);
            totalDuration += duration;
            count++;
        }

        double getAverage() {
            return count == 0 ? 0 : (double) totalDuration / count;
        }
    }
}

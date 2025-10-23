package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;


public class LogFileProcessor {
    private final FileReader fileReader = new FileReader();
    private final Map<String, Action> actionMap = new HashMap<>();

    public LogFileProcessor() {
        // Register actions
        actionMap.put("summary", new SummaryAction());
    }

    public String processLogFiles(List<String> filePaths, String mode, String actionName) {
        if (!validateInputs(filePaths, mode, actionName)) {
            return "Error: Invalid inputs";
        }

        List<InputStream> inputStreams;
        try {
            inputStreams = fileReader.getInputStreams(filePaths);
        } catch (IOException e) {
            return "Error: Issue reading files";
        }

        Extractor extractor = createExtractor(mode);
        Action action = actionMap.get(actionName);

        if (action == null) {
            return "Error: No such action found: " + actionName;
        }

        // Process each InputStream as a stream of lines
        for (InputStream inputStream : inputStreams) {
            try (Stream<String> stream = new BufferedReader(new InputStreamReader(inputStream)).lines()) {
                action.execute(stream, extractor);
            }
        }

        return action.getResult();  // Consolidate and return final results
    }

    private boolean validateInputs(List<String> filePaths, String mode, String actionName) {
        return filePaths != null && !filePaths.isEmpty() && mode != null && actionMap.containsKey(actionName);
    }

    private Extractor createExtractor(String mode) {
        return new Extractor();  // Simplified extractor creation
    }
}
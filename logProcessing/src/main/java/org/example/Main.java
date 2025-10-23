package org.example;


// Main.java
import java.nio.file.Path;
import java.util.List;
import java.util.function.Consumer;
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Example file paths to test the log processor
        List<String> filePaths = Arrays.asList("D:\\project\\logProcessing\\src\\main\\java\\org\\example\\sample-log.txt","D:\\project\\logProcessing\\src\\main\\java\\org\\example\\sample-log2.txt");

        // Specify the mode and action
        String mode = "New";  // This can be customized as needed
        String actionName = "summary";

        // Initialize the LogFileProcessor
        LogFileProcessor logFileProcessor = new LogFileProcessor();

        // Process the files and get the results
        String result = logFileProcessor.processLogFiles(filePaths, mode, actionName);

        // Display the results
        System.out.println(result);
    }
}
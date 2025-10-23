package org.example;

// FileReader.java
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class FileReader {
    public List<InputStream> getInputStreams(List<String> filePaths) throws IOException {
        List<InputStream> inputStreams = new ArrayList<>();
        for (String path : filePaths) {
            inputStreams.add(Files.newInputStream(Paths.get(path)));
        }
        return inputStreams;
    }
}

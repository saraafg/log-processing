package org.example;

import java.util.stream.Stream;

interface Action {
    void execute(Stream<String> lines, Extractor extractor);
    String getResult();
}
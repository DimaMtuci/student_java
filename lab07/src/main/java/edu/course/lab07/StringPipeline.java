package edu.course.lab07;

import java.util.Comparator;
import java.util.List;

public class StringPipeline {

    public List<String> processStrings(List<String> input) {
        return input.stream()
                .filter(s -> s != null && !s.isBlank())
                .map(String::toUpperCase)
                .sorted(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }
}

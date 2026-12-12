package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringPipelineTest {

    @Test
    void testProcessStringsAndImmutability() {
        List<String> mutableInput = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> expectedOriginal = new ArrayList<>(mutableInput);

        StringPipeline pipeline = new StringPipeline();
        List<String> result = pipeline.processStrings(mutableInput);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(expectedOriginal, mutableInput);
    }
}

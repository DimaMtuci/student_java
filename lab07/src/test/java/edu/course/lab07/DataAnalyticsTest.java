package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    void testFilterByStatus() {
        assertTrue(analytics.filterByStatus(List.of(), "VALID").isEmpty());

        DataSample s1 = new DataSample("S-1", "VALID", "Camera", "Cat", 64);
        DataSample s2 = new DataSample("S-2", "RAW", "Lidar", "Dog", 128);
        DataSample s3 = new DataSample("S-3", "VALID", "Camera", "Bird", 32);

        List<DataSample> samples = List.of(s1, s2, s3);

        assertEquals(List.of(s1, s3), analytics.filterByStatus(samples, "VALID"));
        assertTrue(analytics.filterByStatus(samples, "UNKNOWN").isEmpty());
    }

    @Test
    void testGetNormalizedSortedLabels() {
        assertTrue(analytics.getNormalizedSortedLabels(List.of()).isEmpty());

        DataSample s1 = new DataSample("S-1", "VALID", "Camera", " Dog ", 64);
        DataSample s2 = new DataSample("S-2", "RAW", "Lidar", "cat", 128);
        DataSample s3 = new DataSample("S-3", "VALID", "Camera", "DOG", 32);

        List<DataSample> samples = List.of(s1, s2, s3);

        assertEquals(List.of("cat", "dog"), analytics.getNormalizedSortedLabels(samples));
    }

    @Test
    void testCountByLabel() {
        assertTrue(analytics.countByLabel(List.of()).isEmpty());

        DataSample s1 = new DataSample("S-1", "VALID", "Camera", "Dog", 64);
        DataSample s2 = new DataSample("S-2", "RAW", "Lidar", "Cat", 128);
        DataSample s3 = new DataSample("S-3", "VALID", "Camera", "Dog", 32);

        List<DataSample> samples = List.of(s1, s2, s3);
        Map<String, Long> counts = analytics.countByLabel(samples);

        assertEquals(2L, counts.get("Dog"));
        assertEquals(1L, counts.get("Cat"));
    }

    @Test
    void testFindMaxFeaturesSample() {
        assertTrue(analytics.findMaxFeaturesSample(List.of()).isEmpty());

        DataSample single = new DataSample("S-1", "VALID", "Camera", "Cat", 64);
        Optional<DataSample> singleMax = analytics.findMaxFeaturesSample(List.of(single));
        assertTrue(singleMax.isPresent());
        assertEquals(single, singleMax.get());

        DataSample s2 = new DataSample("S-2", "RAW", "Lidar", "Dog", 256);
        DataSample s3 = new DataSample("S-3", "VALID", "Camera", "Bird", 128);

        Optional<DataSample> max = analytics.findMaxFeaturesSample(List.of(single, s2, s3));
        assertTrue(max.isPresent());
        assertEquals(s2, max.get());
    }

    @Test
    void testSortByFeaturesAndIdAndImmutability() {
        assertTrue(analytics.sortByFeaturesAndId(List.of()).isEmpty());

        DataSample s1 = new DataSample("S-2", "VALID", "Camera", "Dog", 64);
        DataSample s2 = new DataSample("S-1", "RAW", "Lidar", "Cat", 64);
        DataSample s3 = new DataSample("S-3", "VALID", "Camera", "Bird", 32);

        List<DataSample> original = new ArrayList<>(List.of(s1, s2, s3));
        List<DataSample> copyBefore = new ArrayList<>(original);

        List<DataSample> sorted = analytics.sortByFeaturesAndId(original);

        assertEquals(List.of(s3, s2, s1), sorted);
        assertEquals(copyBefore, original);
    }
}

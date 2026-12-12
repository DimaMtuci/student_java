package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    public List<DataSample> filterByStatus(List<DataSample> samples, String targetStatus) {
        return samples.stream()
                .filter(sample -> sample.getStatus().equals(targetStatus))
                .toList();
    }

    public List<String> getNormalizedSortedLabels(List<DataSample> samples) {
        return samples.stream()
                .map(sample -> sample.getLabel().trim().toLowerCase())
                .distinct()
                .sorted()
                .toList();
    }

    public Map<String, Long> countByLabel(List<DataSample> samples) {
        return samples.stream()
                .collect(Collectors.groupingBy(
                        DataSample::getLabel,
                        Collectors.counting()
                ));
    }

    public Optional<DataSample> findMaxFeaturesSample(List<DataSample> samples) {
        return samples.stream()
                .max(Comparator.comparingInt(DataSample::getFeatureCount));
    }

    public List<DataSample> sortByFeaturesAndId(List<DataSample> samples) {
        return samples.stream()
                .sorted(Comparator.comparingInt(DataSample::getFeatureCount)
                        .thenComparing(DataSample::getId))
                .toList();
    }
}

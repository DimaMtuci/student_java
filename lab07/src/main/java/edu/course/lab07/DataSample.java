package edu.course.lab07;

import java.util.Objects;

public class DataSample {
    private final String id;
    private final String status;
    private final String source;
    private final String label;
    private final int featureCount;

    public DataSample(String id, String status, String source, String label, int featureCount) {
        this.id = Objects.requireNonNull(id);
        this.status = Objects.requireNonNull(status);
        this.source = Objects.requireNonNull(source);
        this.label = Objects.requireNonNull(label);
        this.featureCount = featureCount;
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public int getFeatureCount() {
        return featureCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataSample that = (DataSample) o;
        return featureCount == that.featureCount &&
               Objects.equals(id, that.id) &&
               Objects.equals(status, that.status) &&
               Objects.equals(source, that.source) &&
               Objects.equals(label, that.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, status, source, label, featureCount);
    }
}

package edu.course.lab08;

public final class DatasetPartitionAnalyzer implements TaskFunction<double[], PartitionStats> {

    @Override
    public PartitionStats apply(double[] partition) throws Exception {
        if (partition == null || partition.length == 0) {
            throw new IllegalArgumentException("Partition must not be null or empty");
        }

        double sum = 0.0;
        for (double value : partition) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Partition contains non-finite value: " + value);
            }
            sum += value;
        }

        return new PartitionStats(sum, sum / partition.length);
    }
}

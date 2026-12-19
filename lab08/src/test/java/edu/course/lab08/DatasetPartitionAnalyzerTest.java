package edu.course.lab08;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class DatasetPartitionAnalyzerTest {

    @Test
    void testAnalyzeDatasetPartitionsConcurrently() throws InterruptedException {
        BatchProcessor<double[], PartitionStats> processor = new BatchProcessor<>();
        DatasetPartitionAnalyzer analyzer = new DatasetPartitionAnalyzer();

        List<double[]> partitions = List.of(
                new double[]{10.0, 20.0, 30.0},
                new double[]{},
                new double[]{2.5, 7.5}
        );

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<PartitionStats>> results = processor.processConcurrently(
                    partitions,
                    analyzer,
                    executor
            );

            assertEquals(3, results.size());

            assertTrue(results.get(0).isSuccess());
            assertEquals(0, results.get(0).index());
            assertEquals(new PartitionStats(60.0, 20.0), results.get(0).value());

            assertFalse(results.get(1).isSuccess());
            assertEquals(1, results.get(1).index());
            assertInstanceOf(IllegalArgumentException.class, results.get(1).error());

            assertTrue(results.get(2).isSuccess());
            assertEquals(2, results.get(2).index());
            assertEquals(new PartitionStats(10.0, 5.0), results.get(2).value());
        } finally {
            executor.shutdown();
        }
        assertTrue(executor.isShutdown());
    }
}

package edu.course.lab08;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    @Test
    void testProcessSequentiallyEmpty() {
        BatchProcessor<String, Integer> processor = new BatchProcessor<>();
        List<TaskResult<Integer>> results = processor.processSequentially(List.of(), String::length);
        assertTrue(results.isEmpty());
    }

    @Test
    void testProcessSequentiallyOrderAndPartialFailure() {
        BatchProcessor<String, Integer> processor = new BatchProcessor<>();
        List<String> inputs = List.of("10", "bad", "30");

        List<TaskResult<Integer>> results = processor.processSequentially(inputs, Integer::parseInt);

        assertEquals(3, results.size());

        assertTrue(results.get(0).isSuccess());
        assertEquals(0, results.get(0).index());
        assertEquals(10, results.get(0).value());

        assertFalse(results.get(1).isSuccess());
        assertEquals(1, results.get(1).index());
        assertInstanceOf(NumberFormatException.class, results.get(1).error());

        assertTrue(results.get(2).isSuccess());
        assertEquals(2, results.get(2).index());
        assertEquals(30, results.get(2).value());
    }

    @Test
    void testProcessConcurrentlyEmptyAndExecutorNotShutdownByProcessor() throws InterruptedException {
        BatchProcessor<String, Integer> processor = new BatchProcessor<>();
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(List.of(), String::length, executor);
            assertTrue(results.isEmpty());
            assertFalse(executor.isShutdown());
        } finally {
            executor.shutdown();
        }
        assertTrue(executor.isShutdown());
    }

    @Test
    void testProcessConcurrentlyPreservesOrderWhenSecondFinishesFirst() throws InterruptedException {
        BatchProcessor<Integer, String> processor = new BatchProcessor<>();
        CountDownLatch secondFinished = new CountDownLatch(1);
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<Integer> inputs = List.of(1, 2);
            List<TaskResult<String>> results = processor.processConcurrently(inputs, item -> {
                if (item == 1) {
                    secondFinished.await();
                    return "first";
                } else {
                    secondFinished.countDown();
                    return "second";
                }
            }, executor);

            assertEquals(2, results.size());
            assertEquals(0, results.get(0).index());
            assertEquals("first", results.get(0).value());
            assertEquals(1, results.get(1).index());
            assertEquals("second", results.get(1).value());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void testProcessConcurrentlyPartialFailureAndImmutability() throws InterruptedException {
        BatchProcessor<String, Integer> processor = new BatchProcessor<>();
        List<String> mutableInputs = new ArrayList<>(List.of("100", "invalid", "200"));
        List<String> copyBefore = new ArrayList<>(mutableInputs);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    mutableInputs,
                    Integer::parseInt,
                    executor
            );

            assertEquals(copyBefore, mutableInputs);
            assertEquals(3, results.size());

            assertTrue(results.get(0).isSuccess());
            assertEquals(100, results.get(0).value());

            assertFalse(results.get(1).isSuccess());
            assertEquals(1, results.get(1).index());
            assertInstanceOf(NumberFormatException.class, results.get(1).error());

            assertTrue(results.get(2).isSuccess());
            assertEquals(200, results.get(2).value());
        } finally {
            executor.shutdown();
        }
    }
}

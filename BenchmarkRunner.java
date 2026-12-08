package performance;

import java.util.Random;

import sorting.MergeSort;
import sorting.QuickSort;

public class BenchmarkRunner {

    private static final int TRIALS = 5;

    private static final int[] INPUT_SIZES = {
            100,
            1000,
            10000,
            100000,
            1000000
    };

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println(" ALGORITHM BENCHMARK RESULTS");
        System.out.println("===================================");

        benchmarkMergeSort();

        benchmarkQuickSort();
    }

    private static void benchmarkMergeSort() {

        System.out.println("\nMERGE SORT");
        System.out.printf("%-15s %-20s%n",
                "Input Size",
                "Average Time (ms)");

        for (int size : INPUT_SIZES) {

            long totalTime = 0;

            for (int trial = 0;
                 trial < TRIALS;
                 trial++) {

                int[] data =
                        generateRandomArray(size);

                MergeSort mergeSort =
                        new MergeSort();

                long start =
                        System.nanoTime();

                mergeSort.sort(
                        data,
                        0,
                        data.length - 1
                );

                long end =
                        System.nanoTime();

                totalTime +=
                        (end - start);
            }

            double averageTimeMs =
                    (totalTime /
                            (double) TRIALS)
                            / 1_000_000.0;

            System.out.printf(
                    "%-15d %-20.4f%n",
                    size,
                    averageTimeMs
            );
        }
    }

    private static void benchmarkQuickSort() {

        System.out.println("\nQUICK SORT");
        System.out.printf("%-15s %-20s%n",
                "Input Size",
                "Average Time (ms)");

        for (int size : INPUT_SIZES) {

            long totalTime = 0;

            for (int trial = 0;
                 trial < TRIALS;
                 trial++) {

                int[] data =
                        generateRandomArray(size);

                QuickSort quickSort =
                        new QuickSort();

                long start =
                        System.nanoTime();

                quickSort.quickSort(
                        data,
                        0,
                        data.length - 1
                );

                long end =
                        System.nanoTime();

                totalTime +=
                        (end - start);
            }

            double averageTimeMs =
                    (totalTime /
                            (double) TRIALS)
                            / 1_000_000.0;

            System.out.printf(
                    "%-15d %-20.4f%n",
                    size,
                    averageTimeMs
            );
        }
    }

    private static int[] generateRandomArray(
            int size) {

        Random random =
                new Random();

        int[] data =
                new int[size];

        for (int i = 0;
             i < size;
             i++) {

            data[i] =
                    random.nextInt(
                            1_000_000
                    );
        }

        return data;
    }
}
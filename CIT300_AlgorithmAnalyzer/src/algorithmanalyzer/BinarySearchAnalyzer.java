package algorithmanalyzer;

import java.util.Arrays;
import java.util.Random;

public class BinarySearchAnalyzer {

    // Generate random array
    public static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10000);
        }
        return arr;
    }

    // Binary Search Algorithm
    public static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    // Measure and Display
    public static void main(String[] args) {
        System.out.println("Algorithm: Binary Search");
        System.out.println("Input Size | Time (ms)");
        System.out.println("----------------------");

        int[] sizes = {100, 500, 1000};
        Random random = new Random();

        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            Arrays.sort(arr);
            int target = arr[random.nextInt(size)];

            long start = System.nanoTime();
            binarySearch(arr, target);
            long end = System.nanoTime();

            double timeMs = (end - start) / 1_000_000.0;
            System.out.printf("%-11d| %.5f%n", size, timeMs);
        }
    }
}

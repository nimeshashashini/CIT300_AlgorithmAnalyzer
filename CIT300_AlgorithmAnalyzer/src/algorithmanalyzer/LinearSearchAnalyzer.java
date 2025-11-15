package algorithmanalyzer;
import java.util.Random;

public class LinearSearchAnalyzer {

    // Generate random array
    public static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10000);
        }
        return arr;
    }

    // Linear Search Algorithm
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Measure and Display
    public static void main(String[] args) {
        System.out.println("Algorithm: Linear Search");
        System.out.println("Input Size | Time (ms)");
        System.out.println("----------------------");

        int[] sizes = {100, 500, 1000};
        Random random = new Random();

        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            int target = arr[random.nextInt(size)];

            long start = System.nanoTime();
            linearSearch(arr, target);
            long end = System.nanoTime();

            double timeMs = (end - start) / 1_000_000.0;
            System.out.printf("%-11d| %.5f%n", size, timeMs);
        }
    }
}

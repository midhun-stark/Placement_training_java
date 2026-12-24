package placement_training_arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Simple_statistics {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            // 1. Sort the array in ascending order
            Arrays.sort(a);

            // 2. Sum the elements excluding the first k and last k
            // Use long for sum to prevent integer overflow (N <= 10^4, Ai <= 10^6)
            long sum = 0;
            for (int i = k; i < n - k; i++) {
                sum += a[i];
            }

            // 3. Calculate average using double division
            double avg = (double) sum / (n - 2 * k);

            // 4. Print with 6 decimal places
            System.out.printf("%.6f%n", avg);
        }

        scanner.close();
    }
}
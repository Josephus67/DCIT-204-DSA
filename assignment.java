import java.util.Scanner;

public class Assignment {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome, Josephus, to the Algorithm Chooser!");
            System.out.println("1. Brute Force Search");
            System.out.println("2. Exhaustive Search for Maximum Subarray Sum");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    performBruteForceSearch(scanner);
                    break;
                case 2:
                    performExhaustiveSearch(scanner);
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void performBruteForceSearch(Scanner scanner) {
        while (true) {
            System.out.print("Enter array size: ");
            int n = scanner.nextInt();
            int[] array = new int[n];

            System.out.println("Enter elements:");
            for (int i = 0; i < n; i++) {
                array[i] = scanner.nextInt();
            }

            System.out.print("Enter target value: ");
            int target = scanner.nextInt();

            long start = System.nanoTime();
            int index = bruteForceSearch(array, target);
            long end = System.nanoTime();

            System.out.println(index != -1
                    ? "Element found at index " + index
                    : "Element not found");

            System.out.println("Runtime: " + (end - start) + " ns");

            System.out.print("Search again? (y/n): ");
            if (!scanner.next().equalsIgnoreCase("y")) break;
        }
    }

    public static void performExhaustiveSearch(Scanner scanner) {
        while (true) {
            System.out.print("Enter array size: ");
            int n = scanner.nextInt();
            int[] array = new int[n];

            System.out.println("Enter elements:");
            for (int i = 0; i < n; i++) {
                array[i] = scanner.nextInt();
            }

            long start = System.nanoTime();
            int maxSum = exhaustiveMaxSubarraySum(array);
            long end = System.nanoTime();

            System.out.println("Maximum subarray sum: " + maxSum);
            System.out.println("Runtime: " + (end - start) + " ns");

            System.out.print("Run again? (y/n): ");
            if (!scanner.next().equalsIgnoreCase("y")) break;
        }
    }

    public static int bruteForceSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) return i;
        }
        return -1;
    }

    public static int exhaustiveMaxSubarraySum(int[] array) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += array[k];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
}

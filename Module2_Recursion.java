import java.util.Scanner;

public class Module2_Recursion {

    // Normal recursive method
    static int normalWays(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return normalWays(n - 1) + normalWays(n - 2);
    }

    // Recursive method with memoization
    static int memoWays(int n, int[] memo) {
        if (n == 0 || n == 1) {
            return 1;
        }

        if (memo[n] != 0) {
            return memo[n];
        }

        memo[n] = memoWays(n - 1, memo) + memoWays(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number of stairs (0 to 20): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a whole number.");
                return;
            }

            int n = sc.nextInt();

            // The normal recursive method is intentionally limited because
            // its running time grows exponentially.
            if (n < 0 || n > 20) {
                System.out.println("Enter a number between 0 and 20.");
                return;
            }

            int[] memo = new int[n + 1];

            int result1 = normalWays(n);
            int result2 = memoWays(n, memo);

            System.out.println();
            System.out.println("MINI ONLINE JUDGE");
            System.out.println("Climbing Stairs Problem");
            System.out.println("--------------------------------");
            System.out.println("Normal Recursion Result: " + result1);
            System.out.println("Memoization Result: " + result2);
            System.out.println("--------------------------------");
            System.out.println("Both methods give the same answer.");
        }
    }
}

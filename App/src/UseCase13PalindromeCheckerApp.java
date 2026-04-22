import java.util.*;

public class UseCase13PalindromeCheckerApp {

    // Method 1: Two-pointer (optimal)
    public static boolean twoPointer(String str) {
        int left = 0, right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Method 2: String reverse
    public static boolean reverseMethod(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }
        return str.equals(reversed);
    }

    // Method 3: Stack-based
    public static boolean stackMethod(String str) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Measure Two-pointer
        long start1 = System.nanoTime();
        boolean res1 = twoPointer(input);
        long end1 = System.nanoTime();

        // Measure Reverse method
        long start2 = System.nanoTime();
        boolean res2 = reverseMethod(input);
        long end2 = System.nanoTime();

        // Measure Stack method
        long start3 = System.nanoTime();
        boolean res3 = stackMethod(input);
        long end3 = System.nanoTime();

        // Display results
        System.out.println("\n--- Results ---");
        System.out.println("Two Pointer: " + res1 + " | Time: " + (end1 - start1) + " ns");
        System.out.println("Reverse:     " + res2 + " | Time: " + (end2 - start2) + " ns");
        System.out.println("Stack:       " + res3 + " | Time: " + (end3 - start3) + " ns");

        sc.close();
    }
}
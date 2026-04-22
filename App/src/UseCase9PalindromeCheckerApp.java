import java.util.Scanner;

public class UseCase9PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        boolean isPalindrome = checkPalindrome(input, 0, input.length() - 1);

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        sc.close();
    }

    // Recursive function
    public static boolean checkPalindrome(String str, int left, int right) {

        // Base condition: crossed or met in middle
        if (left >= right) {
            return true;
        }

        // If mismatch → not palindrome
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }

        // Recursive call shrinking the problem
        return checkPalindrome(str, left + 1, right - 1);
    }
}
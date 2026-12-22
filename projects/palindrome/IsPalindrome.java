import java.util.Scanner;

public class IsPalindrome {

    public static boolean isPalindrome(int n) {
        if (n < 0) return false;

        int original = n;
        int reversed = 0;
        int remaining = n;

        while (remaining != 0) {
            int digit = remaining % 10;
            reversed = (reversed * 10) + digit;
            remaining /= 10;
        }

        return original == reversed;
    }

    public static int countPalindromes(int n) {
        int count = 0;
        for (int i = 0; i <= n; i++) {
            if (isPalindrome(i)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            System.out.println(isPalindrome(n));
            System.out.println(countPalindromes(n));
        }
        scanner.close();
    }
}

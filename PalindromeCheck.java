import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int origNo = number;
        int reversedNo = 0;

        while (number > 0) {
            int digit = number % 10;
            reversedNo = reversedNo * 10 + digit;
            number = number / 10;
        }

        boolean isPalindrome = (origNo == reversedNo);
        System.out.println("Is the number " + origNo + " a Palindrome? " + isPalindrome);

        scanner.close();
    }
}
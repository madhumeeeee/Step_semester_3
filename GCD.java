import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int orig1 = num1;
        int orig2 = num2;

        while (num2 != 0) {
            int remainder = num1 % num2;
            num1 = num2;
            num2 = remainder;
        }

        System.out.println("The GCD of " + orig1 + " and " + orig2 + " is " + num1);
        scanner.close();
    }
}
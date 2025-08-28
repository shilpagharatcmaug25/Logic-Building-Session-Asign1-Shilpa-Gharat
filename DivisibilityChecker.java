import java.util.Scanner;

class DivisibilityChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check divisibility and print custom messages
        if (number % 2 == 0) {
            System.out.println(number + " is divisible by 2: It's an even number.");
        } else {
            System.out.println(number + " is not divisible by 2: It's an odd number.");
        }

        if (number % 3 == 0) {
            System.out.println(number + " is divisible by 3: It's a multiple of 3.");
        } else {
            System.out.println(number + " is not divisible by 3.");
        }

        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5: It ends in 0 or 5.");
        } else {
            System.out.println(number + " is not divisible by 5.");
        }

        scanner.close();
    }
}
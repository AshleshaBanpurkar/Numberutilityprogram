
import java.util.Scanner;

public class Numberutilityprogram {

    // Prime check
    static void checkPrime(int n) {
        if (n <= 1) {
            System.out.println("Not a Prime Number");
            return;
        }

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                System.out.println("Not a Prime Number");
                return;
            }
        }
        System.out.println("Prime Number");
    }

    // Palindrome check
    static void checkPalindrome(int n) {
        int temp = n, rev = 0;

        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }

        if (temp == rev)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome Number");
    }

    // Factorial
    static void factorial(int n) {
        long fact = 1;

        for (int i = 1; i <= n; i++)
            fact *= i;

        System.out.println("Factorial = " + fact);
    }

    // Fibonacci
    static void fibonacci(int n) {
        int a = 0, b = 1;

        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- NUMBER UTILITY PROGRAM ---");
            System.out.println("1. Prime Check");
            System.out.println("2. Palindrome Check");
            System.out.println("3. Factorial");
            System.out.println("4. Fibonacci");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    checkPrime(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter number: ");
                    checkPalindrome(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    factorial(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter number of terms: ");
                    fibonacci(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
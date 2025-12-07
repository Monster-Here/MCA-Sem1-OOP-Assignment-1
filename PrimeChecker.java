import java.util.InputMismatchException;
import java.util.Scanner;

public class PrimeChecker {
    public static boolean isPrime(long n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0) return false;
        long r = (long)Math.sqrt(n);
        for (long i = 3; i <= r; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        long n;
        if (args.length > 0) {
            try {
                n = Long.parseLong(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer argument: " + args[0]);
                return;
            }
        } else {
            try (Scanner sc = new Scanner(System.in)) {
                System.out.print("Enter an integer to check: ");
                try {
                    n = sc.nextLong();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid integer.");
                    return;
                }
            }
        }

        boolean prime = isPrime(n);
        if (prime) {
            System.out.println(n + " is prime.");
        } else {
            System.out.println(n + " is not prime.");
        }
    }
}

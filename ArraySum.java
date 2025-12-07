import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter 10 integers:");
            for (int i = 0; i< numbers.length; i++) {
                numbers[i] = scanner.nextInt() ;

            }
            int sum = 0;
            for (int num : numbers) {
                sum += num;
            }
            System.out.println("Sum of the array elements:" + sum);
        }
    }
    
}

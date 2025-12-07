import java.util.Scanner;

public class CountEvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of list: ");
        int size = sc.nextInt();
        int[] numbers = new int[size];

        System.out.println("enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }
        sc.close();
        int evenCount = 0, oddCount = 0;
        for (int i = 0; i < size; i++) {
            if (numbers[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
            }
            System.out.println("Even numbers count: " + evenCount);
            System.out.println("Odd numbers count: " + oddCount);
        }
            
        }

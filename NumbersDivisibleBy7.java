public class NumbersDivisibleBy7 {
    public static void main(String[] args) {
        int count = 0;
        long sum = 0;

        // Loop through numbers from 101 to 199
        for (int i = 101; i <= 199; i++) {
            // Check if the number is divisible by 7
            if (i % 7 == 0) {
                count++;
                sum += i;
            }
        }
        System.out.println("Numbers greater than 100 and less than 200 divisible by 7:");
        System.out.println("Count: " + count);
        System.out.println("Sum: " + sum);
    
        // verification: print all such numbers
        System.out.println("The numbers are:");
        for (int i = 101; i <= 199; i++) {
            if (i % 7 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}

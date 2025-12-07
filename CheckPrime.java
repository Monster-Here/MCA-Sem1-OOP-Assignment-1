public class CheckPrime {
    public static void main(String[] args) {
        int num = 10;
        boolean isprime = true;
        for (int i = 2; i <= num / 2; i++) {
            if(num % i == 0) {
                isprime = false;
                break;
            }
        }
        System.out.println(num + " is prime: " + isprime);
    }
}
        
   

public class PrimeNumbers {
    public static void main(String[] args) {
        // Loop through numbers from 1 to 10
        for (int i = 1; i <= 10; i++) {
            boolean isPrime = true;
         
            // Check if the number is divisible by any number other than 1 and itself
            for (int j = 2; j < i; j++) {
                if (i%j == 0) {
                    isPrime = false;
                   
                    break;
                }
            }
            
            // If the number is not divisible by any other number, it's prime
            if (isPrime && i > 1) {
                System.out.println(i);
            }
        }

        System.out.println(Math.min(12, 21));//accpet only 2 values 
        System.out.println(Math.random());

      
    }
}
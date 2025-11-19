public class sprime1 {
    public static void main(String[] args) {
        for (int i = 2; i <= 100; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        boolean isPrimeFlag = true; // Initialize the flag to true
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                isPrimeFlag = false; // Set the flag to false if divisible
                break; // No need to continue checking
            }
        }
        return isPrimeFlag; // Return the flag value
    }
}

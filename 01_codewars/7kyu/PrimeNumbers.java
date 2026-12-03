public class PrimeNumbers {
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        
        if (num == 2 || num == 3) {
            return true;
        } 
        
        if (num % 2 == 0 || num % 3 == 0){
            return false;
        }

        int limit = (int) Math.sqrt(num);

        for(int i = 5; i <= limit; i += 6){
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(37));
    }
}

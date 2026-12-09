public class PrimeDecomp {
   
    public static String factors(int n) {
        StringBuilder result = new StringBuilder();

        for(int i = 2; i <= n / i; i = nextDivisor(i)){
            int power = 0;

            while (n % i == 0) {
                power++;
                n /= i;
            }

            if (power > 0) {
                result.append(makePower(i, power));
            }
        }

        if(n > 1){
            result.append(makePower(n, 1));
        }

        return result.toString();
    }

    public static int nextDivisor(int i) {
        if (i == 2) return 3;
        if (i == 3) return 5;

        return i + (i % 6 == 5 ? 2 : 4);
    }

    public static String makePower(int a, int b) {
        return (b == 1) ? String.format("(%d)", a) : String.format("(%d**%d)", a, b);
    }

    public static void main(String[] args) {
        System.out.println(factors(Integer.parseInt(args[0])));
    }      
}

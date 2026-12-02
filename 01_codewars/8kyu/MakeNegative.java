public class MakeNegative {
    public static int makeNegative(int x) {
        return x > 0 ? -x : x;
    }

    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        System.out.println(makeNegative(number)); // Example usage
    }
}

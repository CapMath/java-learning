public class DigitalRoot {
    public static int digitalRoot(int n) {
        while (n > 9) {
            n = Integer.toString(n)
            .chars()
            .map(x -> x - '0')
            .sum();
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println(digitalRoot(Integer.parseInt(args[0])));
    }
}

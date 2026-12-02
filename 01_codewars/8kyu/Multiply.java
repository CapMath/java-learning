public class Multiply {
    public static Double multiply(Double a, Double b) {
        return a * b;
    }

    public static void main(String[] args) {
        Double a = Double.parseDouble(args[0]);
        Double b = Double.parseDouble(args[1]);
        System.out.println(multiply(a, b)); // Example usage
    }
}
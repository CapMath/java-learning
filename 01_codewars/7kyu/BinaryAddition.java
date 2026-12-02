public class BinaryAddition {
    public static String addBinary(int a, int b) {
        return Integer.toBinaryString(a + b);
    }

    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(addBinary(a, b)); // Example usage
    }
}

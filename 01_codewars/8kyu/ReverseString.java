public class ReverseString {
    public static String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static void main(String[] args) {
        String input = args[0];
        System.out.println(reverse(input)); // Example usage
    }
}

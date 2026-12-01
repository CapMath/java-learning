public class EvenOrOdd {
    public static String evenOrOdd(int number) {
        return number % 2 == 0 ? "Even" : "Odd";
    }

    public static void main(String[] args) {
        System.out.println(evenOrOdd(Integer.parseInt(args[0]))); // Example usage
    }
}

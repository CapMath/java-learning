public class IntegerToString {
    public static String intToString(int num) {
        return Integer.toString(num);
    }

    public static void main(String[] args) {
        System.out.println(intToString(Integer.parseInt(args[0]))); // Example usage
    }    
}

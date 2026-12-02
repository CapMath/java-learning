public class Vowels {
    public static int getCount(String str) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String input = args[0];
        System.out.println(getCount(input)); // Example usage
    }
}

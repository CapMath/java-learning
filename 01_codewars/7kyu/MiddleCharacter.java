public class MiddleCharacter {
    public static String getMiddle(String word) {
        char[] letters = word.toCharArray();
        int length = letters.length;
        int middle = length / 2;
        
        if(length % 2 == 0) {
            return "" + letters[middle-1] + letters[middle];
        }

        return "" + letters[middle];
    }

    public static void main(String[] args) {
        System.out.println(getMiddle(args[0])); // Example usage
    }
}

import java.util.HashMap;

public class Scramblies {
    public static boolean scramble(String source, String target) {
        HashMap<Character, Integer> sourceMap = parseWord(source);
        HashMap<Character, Integer> targetMap = parseWord(target);

        for (Character letter : targetMap.keySet()) {
            int required = targetMap.get(letter);
            int actual = sourceMap.getOrDefault(letter, 0);
            if (required > actual) {
                return false;
            }
        }

        return true;
    }

    public static HashMap<Character, Integer> parseWord(String word){
        HashMap<Character, Integer> parsedWord = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            parsedWord.put(c, parsedWord.getOrDefault(c, 0) + 1);
        }

        return parsedWord;
    }

    public static void main(String[] args) {
        System.out.println(scramble("abc", "aba"));
    }
}

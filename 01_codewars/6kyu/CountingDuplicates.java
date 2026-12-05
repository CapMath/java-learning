import java.util.HashMap;

public class CountingDuplicates {
    public static int duplicateCount(String text) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : text.toCharArray()) {
            c = Character.toLowerCase(c);
            if(map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        int counter = 0;

        for (char c : map.keySet()) {
            if(map.get(c) > 1) {
                counter++;
            }
        }
        return counter;
    }

    public static void main(String[] args) {
        System.out.println(duplicateCount(args[0]));
    }
}

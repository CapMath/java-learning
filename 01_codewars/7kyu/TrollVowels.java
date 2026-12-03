public class TrollVowels {
    public static String disemvowel(String str) {
        String result = "";
        for (char c : str.toCharArray()) {
            if("aeoiuAEOIU".indexOf(c) == -1) {
                result += c;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(disemvowel("My beautiflul example!"));
    }
}

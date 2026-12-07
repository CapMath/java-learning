public class Rot13 {
    public static String rot13(String str) {
        String result = "";
        for (char c : str.toCharArray()) {
            if (String.valueOf(Character.toUpperCase(c)).matches("[A-M]")) {
                result += (char)(c + 13);
            } else if (String.valueOf(Character.toUpperCase(c)).matches("[N-Z]")) {
                result += (char)(c - 13);
            } else {
                result += c;
            }
                
        }
        return result;
    }

    public static void main(String[] args) {
        //System.out.println(rot13("Abm1ü"));
        System.out.println(rot13(args[0]));
    }
}
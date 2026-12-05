public class PigLatin {
    public static String pigIt(String str) {
        int strLength = str.length();
        boolean isFirst = true;
        String result = "";
        String toTheEnd = "";
        for (int i = 0; i < strLength; i++) {
            char current = str.charAt(i);
            boolean isLetter = Character.isLetter(current);
            if (isFirst) {
                if (isLetter) {
                    toTheEnd = current + "ay";
                    isFirst = false;
                } else {
                    result += current;
                }
            } else {
                if(isLetter) {
                    result += current;
                } else {
                    isFirst = true;
                    result += toTheEnd + current;
                }
            }

        }

        if (!isFirst) {
            result += toTheEnd;
        }

        return result;

    }

    public static void main(String[] args) {
        System.out.println(pigIt("Hello World!"));
    }
}

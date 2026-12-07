public class FirstNonRepeat {
    public static String firstNonRepeatingLetter(String s) {
        String aggregated = "";
        String duplicated = "";
        int[] points = s.codePoints().toArray();

        for(int i = 0; i <points.length; i++) {
            int charNumLow = Character.toLowerCase(points[i]);
            int charNumBig = Character.toUpperCase(points[i]);
            if (duplicated.indexOf(charNumLow) >= 0 || duplicated.indexOf(charNumBig) >= 0) {
                continue;
            }

            if(aggregated.indexOf(charNumLow) < 0 && aggregated.indexOf(charNumBig) < 0) {
                aggregated += Character.toString(points[i]);
            } else {
                aggregated = aggregated.replace(Character.toString(charNumLow), "");
                aggregated = aggregated.replace(Character.toString(charNumBig), "");
                duplicated += Character.toString(points[i]);
            }
        }
        return aggregated.isEmpty() ? "" : Character.toString(aggregated.codePointAt(0));
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeatingLetter(args[0]));
    }
}
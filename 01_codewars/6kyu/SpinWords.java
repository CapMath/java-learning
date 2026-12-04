public class SpinWords {
    public static String spinWords(String sentence) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.length() >= 5) {
                words[i] = new StringBuilder(word).reverse().toString();
            }
        }
        return String.join(" ", words);
    }

    public static void main(String[] args){
        System.out.println(spinWords(args[0]));
    }
}

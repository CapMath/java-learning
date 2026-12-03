import java.util.Arrays;

public class DigitalCypher {
    public static int[] encode(String message, int key) {
        String keyStr = String.valueOf(key);
        int messageLength = message.length();
        int keyLength = keyStr.length();
        int[] result = new int[messageLength];

        for (int i = 0; i < messageLength; i++){
            int curDigit = Character.getNumericValue(keyStr.charAt(i % keyLength));
            int charNumber = message.charAt(i) - 'a' + 1;
            result[i] = charNumber + curDigit;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(encode("scout", 1939)));
    }
}
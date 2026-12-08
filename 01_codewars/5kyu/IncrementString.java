import java.math.BigInteger;

public class IncrementString {
    public static String incrementString(String str) {
        String numberPart = "";
        int lastDigit = -1;
        
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            if(!Character.isDigit(c)){
                lastDigit = i;
                break;
            }
            
            numberPart = c + numberPart;
        }

        
        if ((numberPart.isEmpty())) {
            return str.substring(0, lastDigit + 1) + "1";
        }

        BigInteger number = new BigInteger(numberPart);
        BigInteger nextVal = number.add(BigInteger.ONE);

        return str.substring(0, lastDigit + 1) + String.format("%0" + numberPart.length() + "d", nextVal);
    }

    public static void main(String[] args) {
        System.out.println(incrementString("1"));
    }
}
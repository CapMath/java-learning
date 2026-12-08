import java.util.Arrays;

public class WeightSort {
	
	public static String orderWeight(String strng) {
		String[] numbers = strng.split(" ");
        Arrays.sort(numbers, WeightSort::myCompare);
        return String.join(" ", numbers);
	}

    public static int getWeight(String valueStr) {
        int weight = valueStr.chars()
            .map(x -> x - '0')
            .sum();
        return weight;
    }

    public static int myCompare(String a, String b) {
        int result = Integer.compare(getWeight(a), getWeight(b));

        if (result == 0) {
            return a.compareTo(b);
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(orderWeight("1234000 22"));
    }
}

public class SumOfPositive {
    public static int sum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            num = Math.max(num, 0); // Ignore negative numbers
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] numbers = {1, -2, 3, 4, -5}; // Example input
        System.out.println(sum(numbers)); // Example usage
    }
}

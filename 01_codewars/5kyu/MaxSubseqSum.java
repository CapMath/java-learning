public class MaxSubseqSum {
  public static int sequence(int[] arr) {
    int sum = 0;
    int maxSum = 0;
    for (int num : arr) {
      sum = Math.max(0, sum + num);
      maxSum = Math.max(maxSum, sum);
    }
    
    return maxSum;
  }

  public static void main(String[] args) {
    int[] test = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    System.out.println(sequence(test));
  }
}

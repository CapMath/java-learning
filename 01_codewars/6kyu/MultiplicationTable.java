import java.util.Arrays;

public class MultiplicationTable {
    public static int[][] multiplicationTable(int n) {
        int [][] multi = new int[n][n];
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                multi[i][j] = (i + 1) * (j + 1);
            }
        }
        return multi;
    }

    public static void main(String[] args) {
        System.out.println(
            Arrays.deepToString(
                multiplicationTable(Integer.parseInt(args[0]))
            )
        );
    }
}
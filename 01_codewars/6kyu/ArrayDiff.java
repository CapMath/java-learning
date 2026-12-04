import java.util.HashSet;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayDiff {
    public static int[] arrayDiff(int[] a, int[] b) {
        HashSet<Integer> excluded = new HashSet<>();
        ArrayList<Integer> remained = new ArrayList<>();

        for(int val : b) {
            excluded.add(val);
        }

        for(int val : a) {
            if (!excluded.contains(val)){
                remained.add(val);
            }
        }

        int size = remained.size();
        int[] result = new int[size]; 

        for (int i = 0; i < size; i++) {
            result[i] = remained.get(i);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 2, 2, 3, 3, 3};
        int[] b = {2};

        System.out.println(Arrays.toString(arrayDiff(a, b)));
    }
}

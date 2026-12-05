import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Arrays;

public class DirReduction {
    public static String[] dirReduc(String[] arr) {
        Deque<String> stack = new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {
            String curElem = arr[i].toUpperCase();
            
            if (stack.isEmpty()) {
                stack.addLast(curElem);
                continue;
            }
            
            String lastElem = stack.getLast();
            
            if (isOpposite(lastElem, curElem)){
                stack.removeLast();
            } else {
                stack.addLast(curElem);
            }
        }
        return stack.toArray(new String[0]);
    }

    public static boolean isOpposite(String a, String b) {
        return (a.equals("NORTH") && b.equals("SOUTH")) ||
            (a.equals("SOUTH") && b.equals("NORTH")) ||
            (a.equals("EAST") && b.equals("WEST")) ||
            (a.equals("WEST") && b.equals("EAST"));
    }

    public static void main(String[] args) {
        String[] seq = new String[] {"NORTH", "SOUTH", "EAST"};
        System.out.println(Arrays.toString(dirReduc(seq)));
    }
}

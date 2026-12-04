import java.util.HashMap;

public class FindOdd {
    public static int findIt(int[] a) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int elem : a){
            if(map.containsKey(elem)) {
                map.put(elem, map.get(elem) + 1);
            } else {
                map.put(elem, 1);
            }
        }

        for (int key : map.keySet()) {
            if(map.get(key) % 2 != 0) {
                return key;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        int [] a = {20, 1, -1, 2, -2, 3, 3, 5, 5, 1, 2, 4, 20, 4, -1, -2, 5};

        System.out.println(findIt(a));
    }
}

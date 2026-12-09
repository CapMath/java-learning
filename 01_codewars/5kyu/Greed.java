import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Greed{
  public static int greedy(int[] dice){
    int result = 0;

    List<Integer> numbers = new ArrayList<>(
      Arrays.stream(dice).boxed().toList()
    );

    for(int i = 1; i <= 6; i++) {
      int occurancy = Collections.frequency(numbers, i);
      if (i == 1 && occurancy < 3) {
        result += occurancy * 100;
      }
      if (i == 1 && occurancy > 3) {
        result += (occurancy - 3) * 100;
      }
      if (i == 5 && occurancy < 3) {
        result += occurancy * 50;
      }
      if (i == 5 && occurancy > 3) {
        result += (occurancy - 3) * 50;
      }
      if (occurancy >= 3) {
        result = (i==1) ? result + 1000 : result + i * 100;
      }
    }

    return result;
  }

  public static void main(String[] args) {
    int[] dices = {2, 3, 4, 6, 2};
    System.out.println(greedy(dices));
  }
}
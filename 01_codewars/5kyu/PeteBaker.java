import java.util.Map;

public class PeteBaker {
  public static int cakes(Map<String, Integer> recipe, Map<String, Integer> available) {
    int bakesNum = Integer.MAX_VALUE;
    if (!available.keySet().containsAll(recipe.keySet())) {
        return 0;
    }

    for (String ingredient : recipe.keySet()) {
        int required = recipe.get(ingredient);
        int actual = available.getOrDefault(ingredient, 0);
        bakesNum = Math.min(bakesNum, actual / required);
    }
    return bakesNum;
  }

  public static void main(String[] args) {
    Map<String, Integer> recipe = Map.of(
        "flour", 500,
        "sugar", 200,
        "eggs", 2
    );

    Map<String, Integer> available = Map.of(
        "flour", 1200,
        "sugar", 1200,
        "eggs", 5,
        "milk", 200
    );

    System.out.println(cakes(recipe, available));
  }
}



import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class LT_2115 {

    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        List<String> result = new ArrayList<>();
        HashSet<String> supply = new HashSet<>();
        for (String x : supplies) {
            supply.add(x);
        }
        int idx = 0;
        for (List<String> x : ingredients) {
            boolean bool = true;
            for (String recipe : x) {
                if (!supply.contains(recipe) && !result.contains(recipe)) {
                    bool = false;
                    break;
                }
            }
            if (bool) {
                result.add(recipes[idx]);
            }
            idx++;
        }
        idx = 0;
        for (List<String> x : ingredients) {
            boolean bool = true;
            for (String recipe : x) {
                if (!supply.contains(recipe) && !result.contains(recipe)) {
                    bool = false;
                    break;
                }
            }
            if (bool && !result.contains(recipes[idx])) {
                result.add(recipes[idx]);
            }
            idx++;
        }
        return result;

    }
}

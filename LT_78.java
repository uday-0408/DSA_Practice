
import java.util.ArrayList;
import java.util.List;

public class LT_78 {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> empty = new ArrayList<>();
        result.add(empty);
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                List<Integer> temp = new ArrayList<>();
                for (int k = i; k <= j; k++) {
                    temp.add(nums[k]);
                }
                if (!result.containsAll(temp)) {
                    result.add(temp);
                }
            }
        }
        return result;
    }
}

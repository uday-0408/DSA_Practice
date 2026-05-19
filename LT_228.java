
import java.util.ArrayList;
import java.util.List;

public class LT_228 {

    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int start = i;
            int end = i;
            int value = 0;
            while ((end < nums.length && nums[start] + (value) == nums[end])) {
                value++;
                end++;
            }
            end--;
            if (start == end) {
                result.add(String.valueOf(nums[start]));
            } else {
                System.out.println(nums[start] + " " + nums[end]);
                result.add(nums[start] + "->" + nums[end]);
                i = end;
            }
        }
        for (String x : result) {
            System.out.println(x);
        }
        return result;
    }

    public static void main(String[] args) {
        LT_228 lt = new LT_228();
        int[] nums = {-2147483648, -2147483647, 2147483647};
        List<String> result = lt.summaryRanges(nums);

    }
}

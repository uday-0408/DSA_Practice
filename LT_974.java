
import java.util.HashMap;
import java.util.Map;

public class LT_974 {

    public static int subarraysDivByK(int[] nums, int k) {
        int count = 0;
        int runningSum = 0;
        Map<Integer, Integer> remainderCount = new HashMap<>();
        remainderCount.put(0, 1); // Initial condition

        for (int num : nums) {
            runningSum += num;
            int remainder = runningSum % k;

            // Handle negative remainder to ensure it falls in [0, k-1]
            if (remainder < 0) {
                remainder += k;
            }

            // Check if remainder exists in the map
            count += remainderCount.getOrDefault(remainder, 0);

            // Update the map
            remainderCount.put(remainder, remainderCount.getOrDefault(remainder, 0) + 1);
        }

        return count;
    }
}

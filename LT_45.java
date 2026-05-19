
import java.util.Arrays;

public class LT_45 {

    public int jump(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n]; // No need for n+1
        Arrays.fill(ans, Integer.MAX_VALUE); // Initialize with max value
        ans[0] = 0; // Start from index 0

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= i + nums[i] && j < n; j++) {
                ans[j] = Math.min(ans[j], ans[i] + 1); // Correct update
            }
        }

        return ans[n - 1]; // Return minimum jumps to reach last index
    }

    public static void main(String[] args) {
        LT_45 lt = new LT_45();
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println(lt.jump(nums));
    }
}

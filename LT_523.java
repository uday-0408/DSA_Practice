import java.util.HashMap;

public class LT_523 {

    public boolean checkSubarraySum(int[] nums, int k) {
        boolean ans = false;
        int sum[] = new int[nums.length];
        HashMap<Integer, Integer> map = new HashMap<>();
        
        sum[0] = nums[0];
        int curSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            curSum += nums[i];
            sum[i] = curSum;
        }

        System.out.print("Prefix sums with module " + k + ":");
        for (int i = 0; i < sum.length; i++) {
            if (k != 0) {   // ✅ avoid divide by zero
                sum[i] = sum[i] % k;
            }
            System.out.print(sum[i] + " ");
        }
        System.out.println();

        map.put(0, -1);  // ✅ important base case

        for (int i = 0; i < sum.length; i++) {
            System.out.println("Map: " + map);
            if (map.containsKey(sum[i]) && i - map.get(sum[i]) > 1) {
                ans = true;
                System.out.println("Subarray found at index " + i);
            }
            map.putIfAbsent(sum[i], i); // ✅ cleaner than ternary
        }
        return ans;
    }

    public static void main(String[] args) {
        LT_523 lt = new LT_523();
        int[] nums = {0, 0};
        int k = 1;
        System.out.println(lt.checkSubarraySum(nums, k));
    }
}

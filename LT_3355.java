
public class LT_3355 {

    public boolean isZeroArray(int[] nums, int[][] queries) {
        int[] temp = new int[nums.length + 1]; // Difference array for efficient range updates

        // Process each query using difference array
        for (int[] query : queries) {
            if (query[0] >= 0 && query[1] < nums.length && query[0] <= query[1]) {
                temp[query[0]]--;
                temp[query[1] + 1]++;
            }
        }

        print(temp);
        int currentDecrement = 0;
        for (int i = 0; i < nums.length; i++) {
            currentDecrement += temp[i]; // Apply prefix sum
            if (nums[i] + currentDecrement > 0) {
                return false; // If nums[i] can't be reduced to 0, return false
            }
        }
        return true;
    }

    void print(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LT_3355 lt = new LT_3355();
        int[] nums = {1, 0, 1};
        int[][] queries = {{0, 2}};
        System.out.println(lt.isZeroArray(nums, queries)); // Expected: true
    }

}

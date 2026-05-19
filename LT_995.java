
public class LT_995 {

    public int minKBitFlips(int[] nums, int k) {
        int count = 0;
        int n = nums.length;
        for (int i = 0; i <= nums.length - k; i++) {
            printArr(nums);
            if (nums[i] == 0) {
                for (int j = 0; j < k && (j + i) < n; j++) {
                    nums[i + j] = (nums[i + j] == 0) ? 1 : 0;
                }
                count++;
            }
        }
        System.out.println("Final");
        printArr(nums);
        for (int x : nums) {
            if (x != 1) {
                return -1;
            }
        }
        return count;
    }

    void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LT_995 lt = new LT_995();
        // int[] nums = {0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0};
        // int k = 5;
        int nums[] = {0, 0, 0, 1, 0, 1, 1, 0};
        int k = 3;
        System.out.println(lt.minKBitFlips(nums, k));
    }

}
// ChatGpt:

class Solution {

    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int flipCount = 0;  // Total flips performed
        int currentFlips = 0;  // Tracks how many flips are affecting the current index
        int[] isFlipped = new int[n]; // Track flip operations

        for (int i = 0; i < n; i++) {
            if (i >= k) {
                currentFlips -= isFlipped[i - k];  // Remove expired flips
            }
            if ((nums[i] + currentFlips) % 2 == 0) { // Needs flipping
                if (i + k > n) {
                    return -1; // Impossible case

                }
                isFlipped[i] = 1;
                currentFlips++;
                flipCount++;
            }
        }
        return flipCount;
    }
}

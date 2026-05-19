public class LT_2444 {

    public long countSubarrays(int[] nums, int minK, int maxK) {
        int lMax = -1;
        int lMin = -1;
        int lastInvalid = -1;
        int right = 0;
        long count = 0;

        while (right < nums.length) {
            if (nums[right] < minK || nums[right] > maxK) {
                lastInvalid = right;
            }
            if (nums[right] == minK) {
                lMin = right;
            }
            if (nums[right] == maxK) {
                lMax = right;
            }

            int temp = Math.min(lMin, lMax);
            if (temp > lastInvalid) {
                for (int i = lastInvalid + 1; i <= temp; i++) {
                    printSubArray(nums, i, right);
                }
                count += (temp - lastInvalid);
            }
            right++;
        }
        return count;
    }

    public void printSubArray(int nums[], int left, int right) {
        System.out.print("Subarray: [");
        for (int i = left; i <= right; i++) {
            System.out.print(nums[i] + ((i != right) ? " " : ""));
        }
        System.out.print("]");
        System.out.println();
    }

    public static void main(String[] args) {
        LT_2444 lt = new LT_2444();
        int[] nums = {1,1,1,2,2,2,1,1,1};
        int minK = 1;
        int maxK = 2;
        System.out.println("Total fixed-bound subarrays: " + lt.countSubarrays(nums, minK, maxK));
    }
}

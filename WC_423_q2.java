import java.util.List;

class Solution {
    public int hasIncreasingSubarrays(List<Integer> nums) {
        int k=nums.size()/2;
        while(k>=2){
            int start = 0;
        
        // Loop through possible start points for two consecutive subarrays
        while (start <= nums.size() - 2 * k) {
            // Check if both the current subarray and the next adjacent subarray are strictly increasing
            if (isStrictlyIncreasing(nums, start, start + k - 1) && isStrictlyIncreasing(nums, start + k, start + 2 * k - 1)) {
                return k;
            }
            start++;
        }
        k--;

        }
    }

    // Helper method to check if a subarray from `start` to `end` is strictly increasing
    private boolean isStrictlyIncreasing(List<Integer> nums, int start, int end) {
        for (int i = start; i < end; i++) {
            if (nums.get(i) >= nums.get(i + 1)) {
                return false;
            }
        }
        return true;
    }
}
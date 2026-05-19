class Solution {
    public int maxSubArray(int[] nums) {
        // Initialize maxSum to the first element of the array
        int maxSum = nums[0];
        // Initialize currentSum to the first element of the array
        int currentSum = nums[0];
        
        // Start from the second element since we initialized with the first
        for (int i = 1; i < nums.length; i++) {
            // Either start a new subarray at nums[i] or extend the current subarray
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            
            // Update maxSum if the current subarray sum is greater
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
}

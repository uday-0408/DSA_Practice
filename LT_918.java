
public class LT_918 {

    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = nums[0];
        int cycle = 0;
        int idx = 0;
        int last = 0;
        while (cycle < 2) {
            ++idx;
            idx = idx % nums.length;
            if (nums[idx] > currentSum + nums[idx]) {
                last = idx;
            }
            currentSum = Math.max(nums[idx], currentSum + nums[idx]);

            System.out.println("last :" + last + " idx :" + idx + " element :" + nums[idx] + " currentSum :" + currentSum + " cycle :" + cycle + " maxSum :" + maxSum);
            maxSum = Math.max(maxSum, currentSum);
            if (idx == 0) {
                cycle++;
            }
        }
        return maxSum;
    }

    public int maxSubarraySumCircular2(int[] nums) {
        int[] num = new int[nums.length * 2];
        int n = nums.length;
        for (int i = 0; i < nums.length; i++) {
            num[i] = nums[i];
            num[2 * n - i - 1] = nums[i];
        }
        for (int x : num) {
            System.out.print(x + " ");
        }
        System.out.println();
        int maxSum = num[0];
        int currentSum = num[0];
        for (int i = 1; i < num.length; i++) {
            currentSum += num[i];
            if (!(currentSum > num[i])) {
                currentSum = num[i];
            }
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }

    public int maxSubarraySumCircular3(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = nums[0];
        int n = nums.length;
        for (int i = 1; i < nums.length; i++) {
            int idx = i;
            int last = idx - 1;

            while (idx != last) {
                currentSum += nums[idx];
                System.out.println("i:"+i+" idx:"+idx+" element:"+nums[idx]+" currentSum:"+currentSum+" last:"+last+" maxSum:"+maxSum);
                if (!(currentSum > nums[idx])) {
                    currentSum = nums[idx];
                }
                if (currentSum > maxSum) {
                    maxSum = currentSum;
                }
                idx++;
                idx = idx % n;
            }
        }
        return maxSum;
    }
    public int maxSubarraySumCircular4(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int n = nums.length;
    
        for (int i = 0; i < n; i++) {
            int currentSum = 0;
            int idx = i;
    
            // Traverse at most 'n' elements to simulate circular subarray
            for (int count = 0; count < n; count++) {
                currentSum += nums[idx];
                System.out.println("Start i:" + i + " idx:" + idx + " element:" + nums[idx] +
                                   " currentSum:" + currentSum + " maxSum:" + maxSum);
                
                maxSum = Math.max(maxSum, currentSum);
                idx = (idx + 1) % n;
            }
        }
        return maxSum;
    }
    public int maxSubarraySumCircular5(int[] nums) {
        int n = nums.length;
        int[] doubled = new int[2 * n];
    
        for (int i = 0; i < 2 * n; i++) {
            doubled[i] = nums[i % n];
        }
    
        int maxSum = Integer.MIN_VALUE;
    
        // Try subarrays starting at each index in original array
        for (int start = 0; start < n; start++) {
            int sum = 0;
            for (int len = 0; len < n; len++) { // Max length = n
                sum += doubled[start + len];
                maxSum = Math.max(maxSum, sum);
            }
        }
    
        return maxSum;
    }
    // Final
    public int maxSubarraySumCircular6(int[] nums) {
        int total = 0;
        int maxSum = nums[0];
        int curMax = 0;
        int minSum = nums[0];
        int curMin = 0;
    
        for (int num : nums) {
            curMax = Math.max(curMax + num, num);
            maxSum = Math.max(maxSum, curMax);
    
            curMin = Math.min(curMin + num, num);
            minSum = Math.min(minSum, curMin);
    
            total += num;
        }
    
        // If all numbers are negative, maxSum is the correct answer
        if (maxSum < 0) return maxSum;
    
        return Math.max(maxSum, total - minSum);
    }
    
    
    public static void main(String[] args) {
        LT_918 lt = new LT_918();
        int []nums={5,-3,5};
        System.out.println(lt.maxSubarraySumCircular5(nums));
    }
}

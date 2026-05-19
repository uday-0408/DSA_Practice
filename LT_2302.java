public class LT_2302 {

    public long countSubarrays(int[] nums, long k) {
        long count = 0;
        long sum = 0;
        int left = 0, right = 0;

        // Check for single digit subarrays first
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < k) {
                System.out.println("Single valid Digit : " + nums[i] + " count: " + (++count));
            }
        }

        // Sliding window logic
        while (right < nums.length) {
            sum += nums[right]; // Add the current element to the sum
            
            // Check if the subarray satisfies the condition
            if (sum * (right - left + 1) < k && left != right) {
                count++;
                System.out.print("-->1.valid Subarray " + "left: " + left + " right: " + right + " sum: " + sum + " product: " + (sum * (right - left + 1)) + " subarray: ");
                printSubarray(nums, left, right);
            } else {
                // Shrink the window when the condition is not satisfied
                while (left < right && sum * (right - left + 1) >= k) {
                    System.out.print(".          Invalid Subarray " + "left: " + left + " right: " + right + " sum: " + sum + " product: " + (sum * (right - left + 1)) + " subarray: ");
                    printSubarray(nums, left, right);
                    sum -= nums[left]; // Remove the element at 'left' from the sum
                    left++; // Move 'left' to the right to shrink the window
                }
                
                // Try removing invalid subarray and check again
                System.out.print("trying to rrmoving the Invalid Subarray " + "left: " + left + " right: " + right + " sum: " + sum + " product: " + (sum * (right - left + 1)) + " subarray: ");
                printSubarray(nums, left, right);
                
                if (sum * (right - left + 1) < k && left != right) {
                    count++;
                    System.out.print("-->2.valid Subarray " + "left: " + left + " right: " + right + " sum: " + sum + " product: " + (sum * (right - left + 1)) + " subarray: ");
                    printSubarray(nums, left, right);
                }
            }
            
            right++; // Expand the window to the right
        }
        return count;
    }
    public long countSubarrays2(int[] nums, long k) {
        int n = nums.length;
        long res = 0, total = 0;
        for (int i = 0, j = 0; j < n; j++) {
            total += nums[j];
            while (i <= j && total * (j - i + 1) >= k) {
                total -= nums[i];
                i++;
            }
            res += j - i + 1;
        }
        return res;
    }
    public long countSubarrays3(int[] nums, long k) {
        int n = nums.length;
        long res = 0, total = 0;
        
        for (int i = 0, j = 0; j < n; j++) {
            
        }
        return res;
    }
    

    public void printSubarray(int nums[], int left, int right) {
        for (int i = left; i <= right; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LT_2302 lt = new LT_2302();
        int num[] = {5, 2, 6, 8, 9, 7}; // Sample input array
        int k = 50; // Target product value
        System.out.println("Ans: " + lt.countSubarrays2(num, k)); // Output the number of valid subarrays
    }
}

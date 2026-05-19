public class LT_2962 {
    public long countSubarrays(int[] nums, int k) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;

        // Step 1: Find the maximum value in the array
        for (int num : nums) {
            max = Math.max(max, num);
        }

        long count = 0;
        int left = 0;
        int maxCount = 0;

        // Step 2: Sliding window
        for (int right = 0; right < n; right++) {
            if (nums[right] == max) maxCount++;

            // Shrink the window until we get at least k max elements
            while (maxCount >= k) {
                count += (n - right);  // all subarrays from [left...right] to [left...n-1]
                if (nums[left] == max) maxCount--;
                left++;
            }
            System.out.print("nums:"+nums[right]+" left:"+left+" right:"+right+" count:"+count+" addition:"+(nums.length-right)+" subarray:");
            printSubarray(nums, left, right);
        }

        return count;
    }
    public void printSubarray(int nums[],int left,int right){
        for(int i=left;i<right;i++){
            System.out.print(nums[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        LT_2962 lt=new LT_2962();
        int nums[]={1,3,2,3,3};
        int k=2;
        System.out.println(lt.countSubarrays(nums, k));
    }
}

public class LT_2918 {
    public long minSum(int[] nums1, int[] nums2) {
        int[] zeroCount = new int[2];
        long sum1 = 0, sum2 = 0;

        for (int num : nums1) {
            if (num == 0) {
                zeroCount[0]++;
                sum1 += 1; // replace 0 with 1 (minimum)
            } else {
                sum1 += num;
            }
        }

        for (int num : nums2) {
            if (num == 0) {
                zeroCount[1]++;
                sum2 += 1; // replace 0 with 1 (minimum)
            } else {
                sum2 += num;
            }
        }

        // Check if one array has no zero and its sum is less than the other
        if (sum1 != sum2) {
            if ((sum1 < sum2 && zeroCount[0] == 0) || (sum2 < sum1 && zeroCount[1] == 0)) {
                return -1;
            }
        }

        // Return the maximum sum after minimum replacements
        return Math.max(sum1, sum2);
    }
}

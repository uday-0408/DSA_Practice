
public class LT_2348 {

    public long zeroFilledSubarray(int[] nums) {
        long count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                long width = 0;
                int j = 0;
                while (i + j < nums.length && nums[i + j] == 0) {
                    j++;
                    width++;
                }
                i += j;
                count += ((width) * (width + 1)) / 2;
                System.out.println("count = " + count + " width = " + width);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LT_2348 obj = new LT_2348();
        int[] nums = {1, 3, 0, 0, 2, 0, 0};
        System.out.println(obj.zeroFilledSubarray(nums));
    }
}

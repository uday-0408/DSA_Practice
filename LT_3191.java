
public class LT_3191 {

    public int minOperations(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] == 0) {
                nums[i] = 1;
                nums[i + 1] = (nums[i + 1] == 0) ? 1 : 0;
                nums[i + 2] = (nums[i + 2] == 0) ? 1 : 0;
                count++;
            }
        }
        for (int x : nums) {
            if (x != 1) {
                return -1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LT_3191 lt_3191 = new LT_3191();
        int[] nums = {1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1};
        System.out.println(lt_3191.minOperations(nums));

    }
}

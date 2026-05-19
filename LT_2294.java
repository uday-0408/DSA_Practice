
import java.util.Arrays;

public class LT_2294 {

    public int partitionArray(int[] nums, int k) {
        int count = 1;
        Arrays.sort(nums);
        System.err.println(Arrays.toString(nums));
        int idx = 0;
        for (int i = 0; i < nums.length; i++) {
            idx = 0;
            while ((idx + i) < nums.length && (nums[i] + k) >= nums[idx + i]) {
                System.out.println((nums[i] + k) + " " + nums[i + idx] + " " + ((nums[i] + k) >= nums[idx + i]) + " i: " + i + " idx: " + idx);
                idx++;
            }
            System.out.println("loop broke");
            // System.out.println("Loop break for :"+i+" "+idx+" "+nums[i]+" "+nums[i+idx]);
            if (idx + i < nums.length) {
                count++;
            }
            i = idx + i-1;
        }
        return count;
    }

    public static void main(String[] args) {
        LT_2294 obj = new LT_2294();
        int[] nums = {2,2,4,5};
        int k = 0;
        System.out.println(obj.partitionArray(nums, k));
    }
}

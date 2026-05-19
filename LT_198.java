
public class LT_198 {

    public int rob(int[] nums) {
        int odd = 0;
        int even = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                even = Math.max(even + nums[i], odd);
            } else {
                odd = Math.max(odd + nums[i], even);
            }
        }
        return Math.max(odd, even);
    }

    public int rob1(int[] nums) {
        int[] ans = new int[nums.length];
        ans[0] = nums[0];
        ans[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < ans.length; i++) {
            ans[i] = Math.max(nums[i] + ans[i - 2], ans[i - 1]);
        }
        for (int x : ans) {
            System.out.print(x + " ");
        }
        return ans[ans.length - 1];
    }

    public static void main(String[] args) {
        LT_198 lt = new LT_198();
        int[] nums = {1, 2, 3, 1};
        System.out.println(lt.rob1(nums)); // Expected: 4
    }
}

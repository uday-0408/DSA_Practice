
public class LT_2560 {

    public int minCapability(int[] nums, int k) {
        int l = Integer.MAX_VALUE, r = Integer.MIN_VALUE;
        for (int x : nums) {
            if (x > r) {
                r = x;
            }
            if (x < l) {
                l = x;
            }
        }
        int ans = Integer.MAX_VALUE;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            System.out.println("l: " + l + ", r: " + r + ", mid: " + mid + ", ans: " + ans);
            System.out.println(check(nums, mid, k));
            if (check(nums, mid, k)) {
                r = mid - 1;
                ans = Math.min(ans, mid);
            } else {
                l = mid + 1;
            }

        }
        return ans;
    }

    boolean check(int[] nums, int mid, int k) {
        int count = 0;
        int idx = 0;
        while (idx < nums.length && count < k) {
            if (nums[idx] <= mid) {
                count++;
                idx += 2;
            } else {
                idx++;
            }
        }
        if (count == k) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        LT_2560 lt = new LT_2560();
        // int[] nums = {4, 22, 11, 14, 25};
        // int k = 3;
        int[] nums = {2, 3, 5, 9};
        int k = 2;
        System.out.println(lt.minCapability(nums, k));
    }
}

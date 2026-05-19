
import java.util.Hashtable;

class Solution_560 {

    public int subarraySum(int[] nums, int k) {
        Hashtable<Integer, Integer> ht = new Hashtable<>();
        int curSum = 0;
        int count = 0;
        ht.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
            curSum += nums[i];
            if (ht.containsKey(curSum - k)) {
                count += ht.get(curSum - k);
            }
            ht.put(curSum, ((ht.get(curSum) == null) ? 0 : ht.get(curSum)) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3};
        int k = 3;
        System.out.println(new Solution_560().subarraySum(nums, k));
    }
}

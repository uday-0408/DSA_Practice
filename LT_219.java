import java.util.HashMap;
import java.util.Map;
// import java.util.HashSet;
class Solution_219{
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            if (seen.containsKey(val) && i - seen.get(val) <= k) {
                return true;
            }
            seen.put(val, i);
        }

        return false;        
    }
    public static void main(String[] args) {
        int num[]={1,2,3,1,2,3};
        System.out.println(new Solution_219().containsNearbyDuplicate(num,2));
    }
}
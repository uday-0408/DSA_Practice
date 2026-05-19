
import java.util.HashSet;

class Solution_41{
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        int max=0;
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
            max=Math.max(max,nums[i]);
        }
        int index=1;
        while (index<max) { 
            if(!hs.contains(index)){
                return index;
            }
            index++;
        }
        return 0;
    }
    public static void main(String[] args) {
        int [] nums={2147483647};
        System.out.println(new Solution_41().firstMissingPositive(nums));
    }
}
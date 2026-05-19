import java.util.HashSet;

class Solution_217{
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(hs.contains(nums[i])){
                return false;
            }else{
                hs.add(nums[i]);
            }
        }
        return true;
    }
}
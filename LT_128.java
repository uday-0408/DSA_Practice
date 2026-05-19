
import java.util.HashSet;

class Solution_128{
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i:nums){
            hs.add(i);
        }
        int max=0;
        for(int i:hs){
            int count=0;
            if(!hs.contains(i-1)){
                count=1;
                int j=i+1;
                while(hs.contains(j)){
                    count++;
                    j++;

                }

            }
            else{
                continue;
            }
            max=Math.max(count, max);
        }
        return max;
    }
    public static void main(String[] args) {
        int nums[]={100,4,200,1,3,2};
        System.out.println(new Solution_128().longestConsecutive(nums));

    }
}
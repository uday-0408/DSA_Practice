
import java.util.*;

class Solution_2563{
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        int rigth=0;
        int left=nums.length-1;
        int count=0;
        for (int x : nums) {
            System.out.print(x+" ");
            
        }
        System.out.println();
        
        int val=nums[rigth]+nums[left];
        while(!(val>=lower && val<=upper) && rigth<left){
            if(val>upper){
                left--;
            }
            if(val<lower){
                rigth++;
            }
            System.out.println(val+" "+rigth+" "+left);
            val=nums[rigth]+nums[left];
        }
        System.out.println("HEllo ");
        for(int i=rigth;i<left;i++){
            for(int j=left;j>i;j--){
                if(nums[i]+nums[j]>=lower && nums[i]+nums[j]<=upper){
                    count++;
                }
            }
        }
        // while(val>=lower && val<=upper){
        //     System.out.println(val+" "+rigth+" "+left);
        //     count+=2;
        //     left--;
        //     rigth++;
        //     val=nums[rigth]+nums[left];
        // }
        
        return count;
    }
    public static void main(String[] args) {
        int []num={0,1,7,4,4,5};
        System.out.print(new Solution_2563().countFairPairs(num, 3, 6));

    }
}
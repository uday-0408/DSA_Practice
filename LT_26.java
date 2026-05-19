class Solution_26{
    public int removeDuplicates(int[] nums) {
       int fast=Integer.MIN_VALUE;
       int slow=Integer.MIN_VALUE;
       int count=0;
       int index=0;
       for(int i=0;i<nums.length;i++){
        if (i==0){
            fast=nums[i];
            slow=nums[i];
            count++;
            // return nums[i];
        }
            fast=nums[i];
            if(fast!=slow){
                nums[index]=slow;
                index++;
                // return fast;
                count++;
            
        }
       }
        return count;
    }
}
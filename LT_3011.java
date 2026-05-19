class Solution_3011{
    public boolean canSortArray(int[] nums) {
        int index=0;
        int minimum=Integer.MAX_VALUE;
        int maximum=Integer.MAX_VALUE;
        int flag=0;
        int bit=findsetbit(nums[0]);
        while(index<nums.length){
            bit=findsetbit(nums[index]);
            int new_maximum=Integer.MIN_VALUE;
            int new_minimum=Integer.MAX_VALUE;
          while(index<nums.length && findsetbit(nums[index])==bit){
            new_maximum=Math.max(new_maximum, nums[index]);
            new_minimum=Math.min(new_minimum, nums[index]);
            index++;
          }
          if(flag==0){
            maximum=new_maximum;
            minimum=new_minimum;
            flag++;
          }else{
            if(maximum>new_minimum){
                return false;
            }
            maximum=new_maximum;
            minimum=new_minimum;
          }
        }
        return true;
    }
    static int findsetbit(int nums){
        int count = 0;
        while(nums > 0){
            if(nums%2==1){
                count++;
            }
            nums=nums/2;
        }
        return count;
    }
    public static void main(String[] args) {
        int[] nums={2,28,9};
        // System.out.println(new Solution_3011().findsetbit(90));
        System.out.println(new Solution_3011().canSortArray(nums));
    }
}
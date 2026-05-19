class Solution_283{
    public void moveZeroes(int[] nums) {
        int left=0;
        // int right=0;
        int count=0;
        while(left<nums.length-1-count){
            if(nums[left]==0){
                count++;
                int right=left;
                while(right<nums.length-1){
                    int temp=nums[right];
                    nums[right]=nums[right+1];
                    nums[right+1]=temp;
                    right++;
                }
            }
            if(nums[left]!=0){
                left++;
            }
        }
        for(int x:nums){
            System.out.print(x+" ");
        }
    }
    public static void main(String[] args) {
        int nums[]={0,0,1};
       new Solution_283().moveZeroes(nums);
    }
}
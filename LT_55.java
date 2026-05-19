class Solution_55{
    public boolean canJump(int[] nums) {
        boolean ans=true;
        int n=nums.length;
        int jump=0;
        int index=0;
        while(jump<n){
            if(nums[jump]==0){
                return  false;
            }
            jump=index+nums[index];
            index=jump;
            System.out.println("JUMP : "+jump);
            
        }
        return ans;
        
    }
    public static void main(String[] args) {
        int[] nums={2,3,1,1,4};
        System.out.println(new Solution_55().canJump(nums));
    }
}
class Solution {
    public void rotate(int[] nums, int k) {
        int ans[]=new int[nums.length];
        int n=nums.length;
        k=k%n;
        for(int i=0;i<n;i++){
            ans[i]=nums[(n-k+i)%n];
        }
        for(int i=0;i<n;i++){
            nums[i]=ans[i];
        }
    }
}
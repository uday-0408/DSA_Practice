class Solution_3254{
    public int[] resultsArray(int[] nums, int k) {
        int ans[]=new int[nums.length-k+1];
        int index=0;
        for(int i=0;i<nums.length-k+1;i++){
            int temp_index=i+1;
            int flag=0;
            System.out.println("i : "+i);
            while(temp_index<i+k){
                System.out.print(nums[temp_index]+" ");
                if(nums[temp_index]!=nums[temp_index-1]+1){
                    ans[index]=-1;
                    flag=1;
                    break;
                }
                temp_index++;
            }
            System.out.print(nums[temp_index]+" ");
            System.out.println();
            if(flag==0){
               ans[index]= nums[temp_index-1];
            }else{
                ans[index]=-1;
            }
            index++;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums={2,2,2,2,2};
        int k=4;
        int ans[]=new Solution_3254().resultsArray(nums, k);
        for(int x:ans){
            System.out.print(x+" ");
        }
    }
}
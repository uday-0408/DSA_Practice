class Solution_75{
    public void sortColors(int[] nums) {
        int c1=0,c2=0,c3=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) c1++;
            else if(nums[i]==1) c2++;
            else if(nums[i]==2) c3++;
        }
        int index=0;
        System.out.println(c1+" "+c2+" "+c3);
        while(index<nums.length){
            if(c1>0){
                nums[index]=0;
                c1--;
            }else if(c2>0){
                nums[index]=1;
                c2--;
            }else if(c3>0){
                nums[index]=2;
                c3--;
            }
            index++;
        }
        for (int x : nums) {
            System.out.print(x+" ");
        }
        
    }
    public static void main(String[] args) {
        int nums[]={2,0,2,1,1,0};
        // System.out.println();
        new Solution_75().sortColors(nums);
    }
}
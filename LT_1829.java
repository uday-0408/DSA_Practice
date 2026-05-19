class Solution_1829{
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int[] preXor=new int[nums.length];
        int xor=0;
        for(int i=nums.length-1;i>=0;i--){
            xor^=nums[i];
        }
        preXor[0]=xor;
        int index=1;
        for(int i=nums.length-1;i>0;i--){
            xor^=nums[i];
            preXor[index++]=xor;
        }
        // for(int y:preXor){
        //     System.out.print(y+" ");
        // }
        System.out.println();
        int[] ans=new int[nums.length];
        int mask=(1<<maximumBit)-1;
        System.out.println(mask);
        for(int i=0;i<ans.length;i++){
            ans[i]=preXor[i]^mask;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] x={2,3,4,7};
        int temp[]=new Solution_1829().getMaximumXor(x, 3);
        for(int y:temp){
            System.out.print(y+" ");
        }
    }
}
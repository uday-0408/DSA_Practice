class LT_2460 {
    public int[] applyOperations(int[] nums) {
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]) {
                nums[i] *= 2;
                nums[i+1]=0;
            }
        }
        for(int i=0;i<nums.length;i++){
            int idx=i;
            while(idx<nums.length){
                if(nums[idx]!=0){
                    nums[i]=nums[idx];
                    nums[idx]=0;
                }
                idx++;
            }
        }
        return nums;
    }
}
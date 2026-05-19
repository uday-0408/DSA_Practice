class Solution_643{
    public double findMaxAverage(int[] nums, int k) {
        int index=0;
        int sum=0;
        double maxAvg=0;
        while(index<k){
            sum+=nums[index];
            index++;
        }
        maxAvg=sum/(double)k;
        for(int i=k;i<nums.length;i++){
            sum=sum-nums[i-k]+nums[i];
            maxAvg=Math.max(maxAvg, sum/(double)k);
        }
        return maxAvg;

    }
    public static void main(String[] args) {
        int nums[]={1};
        System.out.println(new Solution_643().findMaxAverage(nums, 1));
    }
}
public class LT_1419 {
    public int longestSubarray(int[] nums) {
        int zeros=0;
        int maxLength=0;
        int left=0,right=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) zeros++;
            if(zeros>1){
                while(left<i && nums[left]!=0){
                    left++;
                }
                left++;
                zeros--;
            }
            maxLength=Math.max(maxLength,i-left);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        LT_1419 lt=new LT_1419();
        int[] nums={1,1,1};
        System.out.println(lt.longestSubarray(nums));
    }
}

public class LT_3392 {
    public int countSubarrays(int[] nums) {
        int needed=0;
        int count=0;
        for(int i=0;i<nums.length-2;i++){
            needed=(nums[i+1]-(2*nums[i]))/2;
            int mod=(nums[i+1]-(2*nums[i]))%2;
            if(nums[i+2]==needed && mod==0){
                System.out.println(nums[i]+" "+nums[i+1]+" "+nums[i+2]+" needed:"+needed);
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        LT_3392 lt=new LT_3392();
        int nums[]={-1,-5,-1,5,1};
        System.out.println(lt.countSubarrays(nums));
    }
}

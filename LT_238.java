
import java.net.Socket;

class Solution_238{
    public int[] productExceptSelf(int[] nums) {
        int leftPro=1,rigthPro=1;
        int index=0;
        int[] ans=new int[nums.length];
        for(int i=1;i<nums.length;i++){
            System.out.println(nums[i]);
            rigthPro=rigthPro*nums[i];
        }
        ans[0]=rigthPro;
        index++;
        System.err.println(nums[index-1]+" "+leftPro+" "+rigthPro);
        while(index<nums.length){
            if(nums[index]!=0){
                leftPro=leftPro*nums[index-1];
                rigthPro=rigthPro/nums[index];
                System.err.println(nums[index]+" "+leftPro+" "+rigthPro);
                ans[index]=leftPro*rigthPro;
            }else{
                leftPro=1;
                rigthPro=1;
                for(int i=0;i<index;i++){
                    leftPro*=nums[i];
                }
                for(int i=index+1;i<nums.length;i++){
                    rigthPro*=nums[i];
                }
            }
            index++;
        }
        return ans;

    }
    public static void main(String[] args) {
        int[] nums={4,3,2,1,2};
        int[] ans=new Solution_238().productExceptSelf(nums);
        for(int x:ans){
            System.out.print(x+" ");
        }
    }
}
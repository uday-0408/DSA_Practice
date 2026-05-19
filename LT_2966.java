
import java.util.Arrays;

public class LT_2966 {

    public int[][] divideArray(int[] nums, int k) {
        int max = 0;
        int[][] ans = new int[nums.length/3][3];
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        int arr[] = new int[max + 1];
        for (int i : nums) {
            arr[i]++;
        }
        System.err.println(Arrays.toString(arr));
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            while (arr[i]-- > 0) {
                nums[idx++] = i;
            }
        }
        idx=0;
        for(int i=0;i<ans.length;i++){
            ans[i][0]=nums[idx++];
            ans[i][1]=nums[idx++];
            ans[i][2]=nums[idx++];
            if((ans[i][2]-ans[i][0])>k){
                int[][] temp1=new int[0][0];
                return temp1;
            }
            System.err.println(ans[i][0]+" "+ans[i][1]+" "+ans[i][2]);
        }
        System.err.println("Nums : " + Arrays.toString(nums));

        return ans;
    }

    public static void main(String[] args) {
        LT_2966 lt = new LT_2966();
        int[] nums = {2,4,2,2,5,2};
        int k = 2;
        int[][] ans = lt.divideArray(nums, k);
        System.err.println(Arrays.deepToString(ans));
    }
}

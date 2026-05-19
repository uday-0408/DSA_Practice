
import java.util.HashMap;
import java.util.HashSet;

public class LT_2799 {

    public int countCompleteSubarrays(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int minLength = map.size(); 
        System.out.println("Min Length: "+minLength);
        int count = 0;
        for (int i = 0; i < nums.length - minLength+1; i++) {
            int end = i + minLength - 1;
            while (end < nums.length) {
                if (isComplete(i, end, nums) == map.size()) {
                    print(i, end, nums);
                    count++;
                }
                System.out.println("left:"+i+" right:"+end+" isComplete:"+(isComplete(i, end, nums) == map.size()));
                end++;
            }
            // System.out.println("left:"+i+" right:"+end+" isComplete:"+(isComplete(i, end, nums) == map.size()));
                
        }
        return count;
    }

    public int isComplete(int left, int right, int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        while (left <= right) {
            set.add(nums[left]);
            left++;
        }
        return set.size();
    }

    public void print(int left, int right, int nums[]) {
        System.out.println("Subarray");
        while (left <= right) {
            System.out.print(nums[left] + " ");
            left++;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LT_2799 lt = new LT_2799();
        int nums[] = {999,1000,999,1000,999};
        System.out.println("Before");
        System.out.println(lt.countCompleteSubarrays(nums));
        System.out.println("After");
    }
}

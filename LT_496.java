import java.util.Arrays;
import java.util.Hashtable;
import java.util.Stack;

public class LT_496 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[nums1.length];
        for(int i=0;i<nums2.length;i++) {
            // while()
            while(!stack.isEmpty() && nums2[i]>nums1[stack.peek()]){
                int idx=stack.pop();
                result[idx]=nums2[i];
            }
            // stack.push(i);
        }
        return result;
    }
    // Brute force solution
     public int[] nextGreaterElement2(int[] nums1, int[] nums2) {
        // Stack<Integer> stack = new Stack<>();
        Hashtable<Integer, Integer> map = new Hashtable<>();
        for(int i=0;i<nums2.length;i++){
            map.put(nums2[i],i);
        }
        System.out.println("Map: " + map);
        int[] result = new int[nums1.length];
        Arrays.fill(result, -1); // Initialize result with 0
        for(int i=0;i<nums1.length;i++){
            int idx = map.get(nums1[i]);
            System.out.println("Index of " + nums1[i] + " in nums2: " + idx);
            for(int j=idx+1;j<nums2.length;j++){
                if(nums2[j] > nums1[i]) {
                    result[i] = nums2[j];
                    // found = true;
                    break;
                }
            }
            System.out.println("Next greater element for " + nums1[i] + " is: " + result[i]);
        }
        // for(int i=0;i<result.length;i++){
        //     if(result[i] == 0) {
        //         result[i] = -1; // If no greater element found
        //     }
        // }
        return result;
    }
    public static void main(String[] args) {
        LT_496 lt = new LT_496();
        int[] nums1 = {1,3,5,2,4};
        int[] nums2 = {6,5,4,3,2,1,7};
        int[] result = lt.nextGreaterElement2(nums1, nums2);
        System.out.println("Hello");
        for(int num : result) {
            System.out.print(num + " ");
        }
        System.out.println("Hhihi");
        // Output: [-1, 3, -1]
    }
}

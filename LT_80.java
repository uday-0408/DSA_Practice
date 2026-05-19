
import java.lang.reflect.Array;
import java.util.Arrays;

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length <= 2) {
            return nums.length; // If array has 0 or 1 or 2 elements, no duplicates to handle
        }
        
        int index = 2; // Start from the third element
        
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[index - 2]) { // Check if current number can be placed
                nums[index] = nums[i];
                index++;
            }
        }
        
        return index; // The index represents the new length of the modified array
    }
}

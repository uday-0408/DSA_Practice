import java.util.Stack;

public class LT_456 {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<nums.length;i++){
            System.out.println("Processing: " + nums[i]+" Stack: " + stack);
            if(stack.isEmpty() || nums[i] < stack.peek()){
                stack.push(nums[i]);
                continue;
            }
            while(!stack.isEmpty() && stack.peek() <= nums[i]){
                stack.pop();
            }
            if(!stack.isEmpty() && stack.peek() < nums[i]){
                return true;
            }
            stack.push(nums[i]);
        }
        return false;
    }
    public boolean find132pattern2(int[] nums) {
       Stack<Integer> st=new Stack<>();
       int min=Integer.MAX_VALUE;
       for(int i=0;i<nums.length;i++){
        while(!st.isEmpty() && st.peek()<nums[i]){
            int popped = st.pop();
            System.out.println("Processing: " + nums[i] +" Poped: "+popped + " Stack: " + st);
            min=Math.min(min, popped);
            
        }
        if(!st.isEmpty() && st.peek()<nums[i] && min<nums[i] && min<st.peek()){
            System.out.println("Found 132 pattern with: " + min + ", " + st.peek() + ", " + nums[i]);
            System.out.println("Stack: " + st);
            return true;
        }
        st.push(nums[i]);
        System.out.println("Push: " + nums[i] + " Stack: " + st);
       }
       return false;
    }
    // Final version with debugging
    public boolean find132pattern3(int[] nums) {
        Stack<Integer> st=new Stack<>();
        int n=nums.length;
        // int num2=Integer.MIN_VALUE;
        int num3=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            if(nums[i]<num3){
                return true;
            }
            while(!st.isEmpty() && nums[i]>st.peek()){
                num3=st.pop();
                System.out.println("Processing: " + nums[i] + " Poped: " + num3 + " Stack: " + st);
            }
            st.push(nums[i]);
            System.out.println("Push: " + nums[i] + " Stack: " + st);
        }
        return false;
    }
    public static void main(String[] args) {
        LT_456 solution = new LT_456();
        int[] nums = {3,1,4,2};
        System.out.println(solution.find132pattern3(nums)); // Output: false
        nums = new int[]{1,0,1,-4,-3};
        System.out.println(solution.find132pattern3(nums)); // Output: true
    }
}

import java.util.Stack;

public class LT_32 {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); // Base index for valid substring start
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else {
                stack.pop(); // Pop the last unmatched '(' index
                if (stack.isEmpty()) {
                    stack.push(i); // New base for the next valid substring
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LT_32 l = new LT_32();
        String s = "()(()";
        System.out.println(l.longestValidParentheses(s)); // Output: 2
    }
}

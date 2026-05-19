import java.util.Hashtable;

class Solution_76 {
    public String minWindow(String s, String t) {
        Hashtable<Character, Integer> ht1 = new Hashtable<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            ht1.put(c, ht1.getOrDefault(c, 0) + 1);
        }

        Hashtable<Character, Integer> ht2 = new Hashtable<>();
        int left = 0;
        int right = 0;
        String ans = "";
        
        while (right < s.length()) {
            char c = s.charAt(right);
            ht2.put(c, ht2.getOrDefault(c, 0) + 1);

            // Check if we have all characters
            while (containsAll(ht1, ht2)) {
                // Update the answer if this window is smaller
                if (ans.isEmpty() || (right - left + 1 < ans.length())) {
                    ans = s.substring(left, right + 1);
                }

                // The character at the position pointed by `left` is no longer a part of the window
                char leftChar = s.charAt(left);
                ht2.put(leftChar, ht2.get(leftChar) - 1);
                if (ht2.get(leftChar) == 0) {
                    ht2.remove(leftChar);
                }
                left++;
            }
            right++;
        }
        return ans;
    }

    private boolean containsAll(Hashtable<Character, Integer> ht1, Hashtable<Character, Integer> ht2) {
        for (Character key : ht1.keySet()) {
            if (ht2.getOrDefault(key, 0) < ht1.get(key)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "aaaaaaaaaaaabbbbbcdd";
        String t = "abcdd";
        System.out.println(new Solution_76().minWindow(s, t));//abbbbbcdd
    }
}
//
// Working and Logical Path for Minimum Window Substring (LeetCode 76)
//
// 1. Count the frequency of each character in t using ht1.
// 2. Use a sliding window [left, right] on s, tracking character counts in ht2.
// 3. Expand the window by moving right and adding s[right] to ht2.
// 4. When the window contains all required characters (containsAll returns true):
//    a. Update ans if the current window is smaller than previous.
//    b. Shrink the window from the left by removing s[left] from ht2 and incrementing left.
// 5. Repeat until right reaches the end of s.
// 6. Return ans, the smallest window containing all characters of t.
//
// Helper: containsAll(ht1, ht2) checks if the current window has all required characters.
//
// Path:
// - minWindow() is the main function solving the problem.
// - containsAll() is a helper for window validation.
// - main() runs a sample test case.
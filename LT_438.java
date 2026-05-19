import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

class Solution_438 {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        Hashtable<Character, Integer> ht = new Hashtable<>();
        
        // Step 1: Count the frequency of each character in p
        for (int i = 0; i < p.length(); i++) {
            ht.put(p.charAt(i), ht.getOrDefault(p.charAt(i), 0) + 1);
        }
        
        int count = 0;
        int right = 0, left = 0;
        
        // Step 2: Use a sliding window to find anagrams in s
        while (right < s.length()) {
            char right_char = s.charAt(right);
            if (ht.containsKey(right_char)) {
                ht.put(right_char, ht.get(right_char) - 1);
                if (ht.get(right_char) == 0) {
                    count++;
                }
            }

            // Step 3: When the window size matches p's length
            if (right - left + 1 == p.length()) {
                if (count == ht.size()) {
                    list.add(left); // Found an anagram
                }

                // Move the left pointer to shrink the window
                char left_char = s.charAt(left);
                if (ht.containsKey(left_char)) {
                    if (ht.get(left_char) == 0) {
                        count--; // A character is no longer matched completely
                    }
                    ht.put(left_char, ht.get(left_char) + 1);
                }
                left++; // Move the left pointer
            }
            right++; // Expand the window by moving the right pointer
        }

        return list;
    }
}
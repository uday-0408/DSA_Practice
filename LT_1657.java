
// import java.util.Array;
import java.util.Arrays;
import java.util.HashMap;

// Source: https://leetcode.com/problems/determine-if-two-strings-are-close/
public class LT_1657 {

    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        } else {
            HashMap<Character, Integer> map1 = new HashMap<>();
            HashMap<Character, Integer> map2 = new HashMap<>();
            for (int i = 0; i < word1.length(); i++) {
                map1.put(word1.charAt(i), map1.getOrDefault(word1.charAt(i), 0) + 1);
            }
            for (int i = 0; i < word2.length(); i++) {
                map2.put(word2.charAt(i), map2.getOrDefault(word2.charAt(i), 0) + 1);
            }
            if (map1.size() != map2.size()) {
                return false;
            }
            for (char c : map1.keySet()) {
                if (!map2.containsKey(c)) {
                    return false;
                }
            }
            int[] arr1 = new int[map1.size()];
            int[] arr2 = new int[map2.size()];
            int idx = 0;
            for (Integer x : map1.values()) {
                arr1[idx++] = x;
            }
            idx = 0;
            for (Integer x : map2.values()) {
                arr2[idx++] = x;
            }
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    return false;
                }
            }

            return true;
        }

    }
}

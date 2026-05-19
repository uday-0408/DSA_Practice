
import java.util.Hashtable;

public class LT_2131 {

    public int longestPalindrome(String[] words) {
        Hashtable<String, Integer> ht = new Hashtable<>();
        for (String word : words) {
            ht.put(word, ht.getOrDefault(word, 0) + 1);
        }
        boolean middle = false;
        int count = 0;
        System.out.println("HashTable: " + ht);
        for (String key : ht.keySet()) {
            if (ht.get(key) == 0) {
                System.out.println("Skipping key with count 0: " + key);
                continue;
            }
            String reverseKey = key.charAt(1) + "" + key.charAt(0);
            if (key.charAt(0) == key.charAt(1)) {
                System.out.println("Key is a palindrome: " + key + " and middle is " + middle);
                if (ht.get(key) == 1) {
                    if (middle) {
                        continue;
                    } else {
                        count += 2;
                        middle = true;
                    }
                } else {
                    if (middle && ht.get(key) == 1) {
                        continue;
                    } else if (ht.get(key) % 2 == 0) {
                        count += ht.get(key) * 2;
                    } else {
                        count += (ht.get(key) - 1) * 2;
                        if(!middle) {
                            count += 2;
                            middle = true;
                        }
                    }
                }
                // count += 2;
                // middle = true;
                System.out.println("In if: " + key + " " + ht.get(key));
            } else if (ht.containsKey(reverseKey)) {
                int min = Math.min(ht.get(key), ht.get(reverseKey));
                ht.put(reverseKey, 0);
                count += min * 4;
                System.out.println("In else if: " + key + " " + ht.get(key) + " " + reverseKey + " " + ht.get(reverseKey) + " min: " + min);
            } else {
                System.out.println("In else: " + key + " " + ht.get(key) + " " + (reverseKey));
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LT_2131 lt = new LT_2131();
        String[] words = {"qo","fo","fq","qf","fo","ff","qq","qf","of","of","oo","of","of","qf","qf","of"};
        System.out.println(lt.longestPalindrome(words));
    }
}

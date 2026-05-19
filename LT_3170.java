
import java.util.ArrayList;
import java.util.Hashtable;

public class LT_3170 {

    public String clearStars(String s) {
        Hashtable<Character, ArrayList<Integer>> charCount = new Hashtable<>();
        ArrayList<Integer> removable = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            System.out.println("Current char: " + c + "  HashTable: " + charCount);
            // System.out.println();
            if (c != '*') {
                // charCount.put(c, charCount.getOrDefault(c, 0) + 1);
                System.out.println("Array  " + charCount.get(c) + "  Adding index: " + i + " to character: " + c + " " + charCount.contains(c));
                if (charCount.containsKey(c)) {
                    System.out.println(charCount.get(c));
                    charCount.get(c).add(i);
                } else {
                    ArrayList<Integer> indices = new ArrayList<>();
                    indices.add(i);
                    charCount.put(c, indices);
                }
            } else {
                System.out.println("Removing last occurrence of: " + firstChar(charCount));
                // int last = charCount.get(firstChar(charCount)).get(charCount.get(firstChar(charCount)).size() - 1);
                char toRemove = firstChar(charCount);
                int last = charCount.get(toRemove).get(charCount.get(toRemove).size() - 1);
                removable.add(last);
                charCount.get(toRemove).remove(charCount.get(toRemove).size() - 1);
                if (charCount.get(toRemove).isEmpty()) {
                    charCount.remove(toRemove);
                }

            }
            System.out.println("Updated HashTable: " + charCount + " current removable: " + removable);

        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!(removable.contains(i) || s.charAt(i) == '*')) {
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }

    public char firstChar(Hashtable ht) {
        char first = 0;
        while (first < 26) {
            if (ht.containsKey((char) (first + 'a'))) {
                return (char) (first + 'a');
            }
            first++;
        }
        return first;
    }

    public static void main(String[] args) {
        LT_3170 lt = new LT_3170();
        String s = "s*z*";
        System.out.println(lt.clearStars(s)); // Expected output: "abcdefghijklmnopqrstuvwxyz"
    }
}

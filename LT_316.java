
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Set;
import java.util.Stack;

public class LT_316 {

    public String removeDuplicateLetters2(String s) {
        Hashtable<Integer, Character> ht = new Hashtable<>();
        for (Character x : s.toCharArray()) {
            if (!ht.containsValue(x)) {
                ht.put((int) x, x);
            }
        }
        System.out.println("HashTable:" + ht);
        Set<Integer> keySet = ht.keySet();
        Integer[] val = keySet.toArray(new Integer[0]);
        Arrays.sort(val);
        System.out.print("Array after sorting: [");
        for (Integer x : val) {
            System.out.print(x + ",");
            // str.append(ht.get(x));
        }
        System.out.print("]");
        System.out.println();
        StringBuilder str = new StringBuilder();
        for (Integer x : val) {
            // System.out.print(x+",");
            str.append(ht.get(x));
        }
        // System.out.print("]");
        // System.out.println();
        return str.toString();
    }

    public String removeDuplicateLetters(String s) {
        Stack<Character> st = new Stack<>();
        Hashtable<Character, Integer> ht = new Hashtable<>();
        boolean[] visited = new boolean[26];
        for (char x : s.toCharArray()) {
            ht.put(x, ht.getOrDefault(x, 0) + 1);
        }
        System.out.println("Hashtable:" + ht);
        for (char x : s.toCharArray()) {
            if(visited[x-'a']){
                ht.put(x, ht.get(x)-1);
                continue;
            }
            if (!st.isEmpty()) {
                System.out.println("last: " + st.peek() + "(" + (int) st.peek() + ")" + " curr:" + x + "(" + (int) x + ")" + " last's freq :" + ht.get(st.peek()));
                while (!st.isEmpty() && (int) st.peek() > (int) x && ht.get(st.peek()) != 0) {
                    char rmv=st.pop();
                    visited[rmv - 'a'] = false;
                }
                System.out.println("Stack in IF :" + st);
            }

            if (!visited[x - 'a']) {
                st.push(x);
            }
            ht.put(x, ht.get(x) - 1);
            visited[x - 'a'] = true;
            System.out.println("Stack at last: " + st);
        }
        System.out.println(st);
        StringBuilder str=new StringBuilder();
        for(char x:st){
            // System.out.print(x+" ");
            str.append(x);
        }
        return str.toString();
    }

    public static void main(String[] args) {
        LT_316 lt = new LT_316();
        String s = "bbcaac";
        System.out.println(lt.removeDuplicateLetters(s));
    }
}

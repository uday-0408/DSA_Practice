
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class LT_17 {

    public List<String> letterCombinations(String digits) {
        Hashtable<Character, String> table = new Hashtable<Character, String>();
        table.put('2', "abc");
        table.put('3', "def");
        table.put('4', "ghi");
        table.put('5', "jkl");
        table.put('6', "mno");
        table.put('7', "pqrs");
        table.put('8', "tuv");
        table.put('9', "wxyz");
        List<String> result = new ArrayList<String>();
        if (digits.length() == 0) {
            return result;
        }
        String[] s1 = table.get(digits.charAt(0)).split("");
        if (digits.length() == 1) {
            for (String s : s1) {
                if (!s.equals("")) {
                    result.add(s);
                }
            }
            return result;
        }
        for (int i = 1; i < digits.length(); i++) {
            String[] s2 = table.get(digits.charAt(i)).split("");
            s1 = getMergeList(s1, s2);
        }
        for (String s : s1) {
            if (!s.equals("")) {
                result.add(s);
            }
        }
        return result;
    }

    String[] getMergeList(String[] s1, String[] s2) {
        String[] res = new String[s1.length * s2.length];
        int k = 0;
        for (int i = 0; i < s1.length; i++) {
            for (int j = 0; j < s2.length; j++) {
                String s = s1[i] + s2[j];
                res[k++] = s;
            }
        }
        return res;
    }
}

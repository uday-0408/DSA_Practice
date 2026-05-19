
import java.util.HashMap;

public class LT_767 {

    public String reorganizeString(String s) {
        StringBuilder ans = new StringBuilder("");
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            hm.put(s.charAt(i), hm.getOrDefault(s.charAt(i), 0) + 1);
        }
        System.out.println("Hashmap: " + hm);
        int maxfreq = 0;
        for (Integer val : hm.values()) {
            maxfreq = Math.max(maxfreq, val);
            if (val > (s.length() + 1) / 2) {
                return "";
            }
        }
        System.out.println("Max freq: " + maxfreq);
        while (!hm.isEmpty()) {
            for (Character x : hm.keySet()) {
                ans.append(x);
                hm.put(x, hm.get(x) - 1);
                if (hm.get(x) < 1) {
                    hm.remove(x);
                }
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        LT_767 lt = new LT_767();
        String s = "aabbccc";
        System.out.println(lt.reorganizeString(s));
    }
}

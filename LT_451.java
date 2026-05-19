
import java.util.HashMap;

public class LT_451 {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Integer, String> revmap = new HashMap<>();
        for (char x : s.toCharArray()) {
            if (map.containsKey(x)) {
                map.put(x, map.get(x) + 1);
            } else {
                map.put(x, 1);
            }
        }
        int max = 0;
        StringBuilder sb = new StringBuilder();
        for (Character key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
            max = Math.max(max, map.get(key));
            if(revmap.containsKey(map.get(key))){
                revmap.put(map.get(key),revmap.get(map.get(key))+"-"+key);
            }else{
                revmap.put(map.get(key),key+"");
            }
        }
        for (int i = max; i >= 1; i--) {
            if (revmap.containsKey(i) && revmap.get(i).length() == 0) {
                String ch = revmap.get(i);
                for (int j = 0; j < i; j++) {
                    sb.append(ch);
                }
            }else if(revmap.containsKey(i) && revmap.get(i).length() > 0){
                String[] chars = revmap.get(i).split("-");
                for(String ch : chars){
                    for (int j = 0; j < i; j++) {
                        sb.append(ch);
                    }
                }
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        LT_451 lt = new LT_451();
        System.out.println(lt.frequencySort("tree"));
    }
}

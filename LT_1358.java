
import java.util.HashMap;

class LT_1358 {
    public int numberOfSubstrings(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int res = 0;
        map.put('a', 0);
        map.put('b', 0);
        map.put('c', 0);
        for(int left=0,right=0;right<s.length();right++){
            map.put(s.charAt(right), map.get(s.charAt(right))+1);
            while(map.get('a')>0 && map.get('b')>0 && map.get('c')>0){
                res += s.length()-right;
                map.put(s.charAt(left), map.get(s.charAt(left))-1);
                left++;
            }
        }
        return res;
    }
}
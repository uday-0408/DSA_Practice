// import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

class Solution_49{
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> arr=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for (String str : strs) {
            char[] c = str.toCharArray();
            Arrays.sort(c);
            System.out.println(" this is c :"+c.toString());
            if (map.containsKey(Arrays.toString(c))) {
                map.get(Arrays.toString(c)).add(str);
            } else {
                List<String> l=new ArrayList<>();
                l.add(str);
                map.put(Arrays.toString(c), l);
            }
            // map.put(Arrays.toString(c),map.getOrDefault(c.toString(), new List<>()));
        }
        for (String key : map.keySet()) {
            arr.add(map.get(key));
        }
        return arr;
    }
    public static void main(String[] args) {
        String[] str={"eat","tea","tan","ate","nat","bat"};
        System.out.println(new Solution_49().groupAnagrams(str));
    }
}
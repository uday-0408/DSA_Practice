
import java.util.Hashtable;

class LT_205 {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        int index=0;
        boolean ans=true;
        Hashtable<Character,Character> ht=new Hashtable<>();
        while(index<s.length()){
            if(ht.containsKey(s.charAt(index))){
                if(ht.get(s.charAt(index))!=t.charAt(index)){
                    ans=false;
                }
            }else{
                if(ht.containsValue(t.charAt(index))){
                    ans=false;
                }
                ht.put(s.charAt(index), t.charAt(index));
            }

        }
        return ans;
    }
}
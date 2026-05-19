
import java.util.Hashtable;

class Solution_290{
    public boolean wordPattern(String pattern, String s) {
        Hashtable<Character,String> t=new Hashtable<>();
        String[] words=s.split(" ");
        for(int i=0;i<words.length;i++){
            if(!t.containsKey(pattern.charAt(i)) && !t.containsValue(words[i])){
                t.put(pattern.charAt(i),words[i]);
            }
            else if(t.containsKey(pattern.charAt(i)) && t.get(pattern.charAt(i)).equals(words[i])){
                continue;
                // System.out.println("hello ");
            }
            else{
                return false;
            }
        }
        return true;
    }
}
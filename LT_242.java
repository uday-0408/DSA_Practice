
import java.util.Hashtable;

class Solution_242{
    public boolean isAnagram(String s, String t) {
        Hashtable<Character,Integer> ht=new Hashtable<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(ht.containsKey(c)){
                // System.out.println(ht);
                ht.put(c,(ht.get(c))+1);
            }else{
                // System.out.println(ht+" "+c+" "+ht.containsKey(c));
                ht.put(c, 1);
            }
        }
        // System.out.println("++++++++++++++++++");
        // System.out.println(ht);
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            System.out.println(ht);
            if(!ht.containsKey(c)){
                // System.out.println(c);
                return false;
            }else{
                if(ht.get(c)==1){
                    ht.remove(c);
                }else{
                    ht.put(c,ht.get(c)-1);
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
       String s="anagram";
       String t="nagaram";
       System.out.println(new Solution_242().isAnagram(s, t));
    }
}

import java.util.Hashtable;

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Hashtable<Integer,Character> ht=new Hashtable<>();
        for(int i=0;i<magazine.length();i++){
            if(ht.contains(magazine.charAt(i))){
                int count=ht.get(magazine.charAt(i));
                ht.put(count++,magazine.charAt(i));
            }else{
                ht.put(0, magazine.charAt(i));
            }
        }
        for(int i=0;i<ransomNote.length();i++){
            if(!ht.contains(ransomNote.charAt(i))){
                return false;
            }else{
                int count=ht.get(ransomNote.charAt(i));
                ht.put(count--,ransomNote.charAt(i));
            }
        }
        return true;
    }
}
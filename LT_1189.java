
import java.util.Hashtable;

public class LT_1189 {
    public int maxNumberOfBalloons(String text) {
        Hashtable<Character,Integer> ht=new Hashtable<>();
        // balloon
        ht.put('b', 0);
        ht.put('a',0);
        ht.put('l',0);
        ht.put('o',0);
        ht.put('n',0);
        for(char x : text.toCharArray()){
            if(ht.containsKey(x)){
                ht.put(x,ht.get(x)+1);
            }
        }
        int count=Integer.MAX_VALUE;
        count=Math.min(count,ht.get('b'));
        count=Math.min(count,ht.get('a'));
        count=Math.min(count,ht.get('l')/2);
        count=Math.min(count,ht.get('o')/2);
        count=Math.min(count,ht.get('n'));
        return count;
    }
}

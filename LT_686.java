
import java.util.Hashtable;

public class LT_686 {
    public int repeatedStringMatch(String a, String b) {
       Hashtable<Character,Integer> ht=new Hashtable<>();
       for(int i=0;i<a.length();i++){
        ht.put(a.charAt(i),ht.getOrDefault(a.charAt(i), 0)+1);
       }
       char start=b.charAt(0);
       int idx=0;
       while(idx<a.length() && ht.get(start)>0 && a.charAt(idx)!=start){
        idx++;
       }
       int count=0;
       for(int i=0;i<b.length();i++){
        if(a.charAt((idx+i)%a.length())!=b.charAt(i)){
            return -1;
        }
       }
       idx++;
       int m=b.length()-(a.length()-idx);
       count++;
       int t=m/a.length();
       
       m=m%a.length();
       if(m!=0){
        t++;
       }
       count+=t;
        int repetitionsRequired = (int) Math.ceil((double) b.length() / a.length());
       return repetitionsRequired;
    }
     public int repeatedStringMatch2(String a, String b) {
        StringBuilder repeatA = new StringBuilder(a);
        int count = 1;

        while (repeatA.length() < b.length()) {
            repeatA.append(a);
            count++;
            if (repeatA.toString().contains(b)) return count;
        }

        // Check with one more repetition
        repeatA.append(a);
        count++;
        if (repeatA.toString().contains(b)) return count;

        return -1;
    }
    public static void main(String[] args) {
        LT_686 lt = new LT_686();
        System.out.println(lt.repeatedStringMatch("abcd", "cdabcdab")); //
    }
}

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LT_692 {
    public List<String> topKFrequent1(String[] words, int k) {

        HashMap<String,Integer> map=new HashMap<>();
        List<String> Ans=new ArrayList<>();    
         for(String w:words){
             map.put(w,map.getOrDefault(w,0)+1);
         }
         HashMap<Integer,String> revmap=new HashMap<>();
         int max=0;
        //  String[] max_words=new String[k];
         for(String x:map.keySet()){
                max=Math.max(max,map.get(x));
                if(revmap.containsKey(map.get(x))){
                    revmap.put(map.get(x),revmap.get(map.get(x))+"-"+x);
                }else{
                    revmap.put(map.get(x),x+"");
                }
         }
         for(int i=max;i>=1 && k>0;i--){
            if(revmap.containsKey(i) && revmap.get(i).length()>0){
                String[] temp_words=revmap.get(i).split("-");
                for(String w:temp_words){
                    if(k==0) break;
                    Ans.add(w);
                    k--;
                }
            }
         } 
         Ans.sort((s1,s2)->s1.compareTo(s2));
         System.out.println(Ans);
         return Ans;
    }

    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        
        // count frequency
        for(String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        // put all words in list
        List<String> Ans = new ArrayList<>(map.keySet());

        // sort using correct comparator
        Ans.sort((a, b) -> {
            if (map.get(a).equals(map.get(b))) {
                return a.compareTo(b);  // same freq → lexicographical ASC
            }
            return map.get(b) - map.get(a); // higher freq first
        });

        // return first k words
        return Ans.subList(0, k);
    }
    public static void main(String[] args) {
        LT_692 lt=new LT_692();
        String[] words={"the","day","is","sunny","the","the","the","sunny","is","is"};
        System.out.println(lt.topKFrequent(words,4));
    }
}

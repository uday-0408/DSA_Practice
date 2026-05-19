
import java.util.Arrays;
import java.util.Hashtable;

public class LT_1128 {
    public int numEquivDominoPairs(int[][] dominoes) {
        Hashtable<String,Integer> map = new Hashtable<>();
        for(int i=0;i<dominoes.length;i++){
            int[] domino = dominoes[i];
            Arrays.sort(domino);
            map.put(domino[0]+","+domino[1],map.getOrDefault(domino[0]+","+domino[1],0)+1);
        }
        int max=0;
        for(String x:map.keySet()){
            System.out.println("["+x+"] :"+map.get(x));
        }
        for (Integer x : map.values()) {
            max=Math.max(x, max);
        }
        return max;
    }
    public static void main(String[] args) {
        LT_1128 lt = new LT_1128();
        int[][] dominoes = {{1,2},{1,2},{1,1},{1,2},{2,2}};
        System.out.println(lt.numEquivDominoPairs(dominoes));
    }
}

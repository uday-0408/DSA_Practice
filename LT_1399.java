
import java.util.Hashtable;

public class LT_1399 {
    public int countLargestGroup(int n) {
        Hashtable<Integer,Integer> ht=new Hashtable<>();
        for(int i=1;i<=n;i++){
            int sumOfDigits = sumDigits(i);
            ht.put(sumOfDigits,ht.getOrDefault(sumOfDigits, 0)+1);
        }
        int maxGroupSize = 0;
        int count=0;
        for(int x:ht.keySet()){
            if(ht.get(x) > maxGroupSize) {
                maxGroupSize = ht.get(x);
                count = 1;
            }else if(ht.get(x)==maxGroupSize){
                count++;
            }
        }
        System.out.println(ht);
        return count;
    }
    public int sumDigits(int n){
        int sum=0;
        while(n>0){
            sum+=n%10;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        LT_1399 solution = new LT_1399();
        System.out.println(solution.countLargestGroup(14));
    }
}

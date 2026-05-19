
import java.util.Hashtable;

public class LT_1512 {
    public int numIdenticalPairs(int[] nums) {
        Hashtable<Integer,String> ht=new Hashtable<>();
        for(int i=0;i<nums.length;i++){
            if(ht.containsKey(nums[i])){
                ht.put(nums[i], (ht.getOrDefault(nums[i], ""))+"."+i);
            }else{
                ht.put(nums[i], i+"");
            }
        }
        System.out.println(ht);
        int ans=0;
        for(int x:ht.keySet()){
            int count=0;
            if(ht.get(x).length()!=1){
                int n=(ht.get(x)).split("\\.").length;
                ans+=((n)*(n-1))/2;
            }
        }
        return ans;
    }
    public int numIdenticalPairs2(int[] nums) {
        Hashtable<Integer,Integer> ht=new Hashtable<>();
        for(int i=0;i<nums.length;i++){
            ht.put(nums[i],(ht.getOrDefault(nums[i], 0))+1);
        }
        System.out.println(ht);
        int ans=0;
        for(int x:ht.keySet()){
            int n=ht.get(x);
            ans+=(n*(n-1))/2;
        }
        return ans;
    }
    public static void main(String[] args) {
        LT_1512 lt = new LT_1512();
        int[] nums = {4,6,5,2,3,2,2,5,3,3,6,1,2};
        System.out.println(lt.numIdenticalPairs2(nums));

    }
}

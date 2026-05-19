import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LT_2766 {
    public List<Integer> relocateMarbles(int[] nums, int[] moveFrom, int[] moveTo) {
        List<Integer> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int i=0;i<moveFrom.length;i++){
            set.remove(moveFrom[i]);
            set.add(moveTo[i]);
        }
        for(int num:set){
            ans.add(num);
        }
        Collections.sort(ans);
        return ans;
    }
    public static void main(String[] args) {
        LT_2766 lt=new LT_2766();
        int[] nums={4,6,6,9,18};
        int[] moveFrom={18,6,17,4,9,19,2};
        int[] moveTo={23,17,20,19,11,2,20};
        List<Integer> ans=lt.relocateMarbles(nums, moveFrom, moveTo);
        System.out.println(ans);
    }
}

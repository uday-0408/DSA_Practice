import java.util.*;

// import com.sun.tools.javac.util.List;

class Solution_1431{
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ans=new ArrayList<>();int max=Integer.MIN_VALUE;
        int maxvalue=Integer.MIN_VALUE;
        for(int x:candies){
            maxvalue=Math.max(x, maxvalue);
        }
        for (int i = 0; i < candies.length; i++) {
            if(candies[i]+extraCandies>=maxvalue){
                ans.add(true);
            }else{
                ans.add(false);
            }
            
        }
        return ans;
    }
}
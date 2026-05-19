import java.lang.reflect.Array;
import java.util.Arrays;

class Solution_56{
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0], b[0]));
        int[][] ans=new int[intervals.length][2];
        int index=0;
        for(int i=0;i<intervals.length;i++){
            if(i==0 || intervals[i][0]>ans[index-1][1]){
                ans[index++]=intervals[i];
            }
            else{
                ans[index-1][1]=Math.max(ans[index-1][1],intervals[i][1]);
            }
        }
        for (int i = 0; i < ans.length; i++) { // Iterate through rows
            for (int j = 0; j < ans[i].length; j++) { // Iterate through columns
                System.out.print(ans[i][j] + " "); // Print each element
            }
            System.out.println(); // Newline after each row
        }
        // return ans;
        return Arrays.copyOfRange(ans, 0, index);//requrment is that we need to return the array of size index

    }
    public static void main(String[] args) {
        int[][] intervals={{1,3},{2,6},{8,10},{15,18}};
        int[][] ans=new Solution_56().merge(intervals);
    }
}
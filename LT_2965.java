
import java.util.HashSet;

class LT_2965 {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int[] ans=new int[2];
        int n=grid.length;
        int missing=((n*n)*((n*n)+1))/2;
        HashSet<Integer> set=new HashSet<>();
        System.out.println(missing);
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(set.contains(grid[i][j])){
                    ans[0]=grid[i][j];
                }else{
                    set.add(grid[i][j]);
                }
                missing-=grid[i][j];
                System.out.println("Inside the loop"+missing);
            }
        }
        ans[1]=missing+ans[0];
        return ans;
    }
    public static void main(String[] args) {
        LT_2965 lt=new LT_2965();
        int[][] grid = {{9,1,7},{8,9,2},{3,4,6}};
        int[] ans=lt.findMissingAndRepeatedValues(grid);
        System.out.println(ans[0]+" "+ans[1]);
    }
}
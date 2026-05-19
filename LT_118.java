// import.java.util.List;
import java.util.ArrayList;
import java.util.List;
class Solution_118{
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> arr=new ArrayList<>();
        for(int i=1;i<=numRows;i++){
            List<Integer> temp=new ArrayList<>();
            for(int j=1;j<=i;j++){
                int value=1;
                if(i==j){
                    value=1;
                }
                else{
                    int n=i-1;
                    int r=j-1;
                    for(int k=1;k<=r;k++){
                        value *= (n - k + 1);
                        value /= k; 
                        System.out.print(value+" ");
                    }
                    System.out.print("I and J : ");
                    System.out.println(" "+i+" "+j);
                }
                temp.add(value);
            }
            arr.add(temp);
        }
        return arr;
    }
    public static void main(String[] args) {
        List<List<Integer>> arr=new ArrayList<>();
        arr=new Solution_118().generate(5);
        for (List<Integer> list : arr) {
            System.out.println(list);
        }
    }
}
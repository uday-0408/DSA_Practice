
import java.util.ArrayList;
import java.util.Hashtable;

class Solution_73{
    public void setZeroes(int[][] matrix) {
        Hashtable<String,ArrayList<Integer>> ht=new Hashtable<>();
        ht.put("R",new ArrayList<>());
        ht.put("C",new ArrayList<>());
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    ht.get("R").add(i);
                    ht.get("C").add(j);

                }

            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(ht.get("R").contains(i) || ht.get("C").contains(j)){
                    matrix[i][j]=0;
                }
            }
        }
    }
}
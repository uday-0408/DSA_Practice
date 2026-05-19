
import java.util.ArrayList;
import java.util.List;

public class LT_54 {

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return result;
        }
        int count=matrix.length*matrix[0].length;
        boolean left=false;
        boolean down=true;
        int idx=0;
        while(idx<count){
            if(!left){
                for(int i=0;i<matrix.length;i++){
                    result.add(matrix[i][idx]);
                }
            }else{
                for(int i=matrix.length-1;i>=0;i--){
                    result.add(matrix[i][idx]);
                }
            }
            if(down){
                for(int i=idx+1;i<matrix[0].length;i++){
                    result.add(matrix[matrix.length-1][i]);
                }
            }
            idx++;
            left = !left;
        }
        return result;
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        LT_54 driver = new LT_54();
        driver.spiralOrder(matrix);
    
    }
}

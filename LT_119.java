import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> arr=new ArrayList<>();
        arr.add(1);
        int n = rowIndex - 1; 
        for (int j = 1; j <= rowIndex; j++) {  
            int value = 1;  
            for (int k = 1; k < j; k++) { 
                value *= (n - k + 1);
                value /= k; 
                System.out.print(value + " "); 
            }
            arr.add(value); 
        }
        return arr;
    }
}
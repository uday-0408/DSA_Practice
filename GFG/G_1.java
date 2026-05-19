
import java.util.Arrays;

// package GFG;

class G_1 {
     public int getSecondLargest(int[] arr) {
            // code here
            Arrays.sort(arr);
            // return arr[arr.length-2];
            int f=arr[arr.length-1];
            for(int i=arr.length-1;i>=0;i++){
                if(arr[i]<f){
                    return arr[i];
                }
            }
            return -1;
    }
    public static void main(String[] args) {
        G_1 g = new G_1();
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(g.getSecondLargest(arr)); // Output: 4
    }
}

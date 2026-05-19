
import java.awt.font.NumericShaper;

public class LT_338 {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        for(int i=0;i<=n;i++){
            res[i] = Integer.bitCount(i);
        }
        return res;
    }
    // int numberOfBits(int n){
    //     String num=Integer.toBinaryString(n);
    //     int count = 0;
    //     for(int i=0;i<num.length();i++){
    //         if(num.charAt(i)=='1'){
    //             count++;
    //         }
    //     }
    //     return count;
    // }
}

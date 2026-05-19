
import java.util.Arrays;

public class LT_1304 {
    public int[] sumZero(int n) {
        int[] res = new int[n];
        int left = 0;
        int right = n - 1;
        int num = 1;
        while (left < right) {
            res[left] = num;
            res[right] = -num;
            left++;
            right--;
            num++;
        }
        return res;
    }
    public static void main(String[] args) {
        LT_1304 lt=new LT_1304();
        int n=5;
        int[] ans=lt.sumZero(n);
        System.out.println(Arrays.toString(ans));
    }
}

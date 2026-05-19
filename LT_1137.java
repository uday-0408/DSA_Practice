
public class LT_1137 {

    public int tribonacci(int n) {
        int count = 0;
        int a = 1, b = 1, c = 0;
        if (n == 0) {
            return 0;
        }
        if (n == 1 || n == 2) {
            return 1;
        }
        for (int i = 0; i < n - 2; i++) {
            count = a + b + c;
            c = b;
            b = a;
            a = count;
        }
        return count;
    }
}

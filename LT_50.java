public class LT_50 {
    public double myPow(double x, int n) {
        double ans = 1.0;
        if (n == 0 || x==1.0) {
            return 1.0;
        }
        if (n == Integer.MIN_VALUE) {
            return myPow(x * x, n / 2);
        }
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                ans *= x;
            }
        } else {
            for (int i = 0; i < (-1 * n); i++) {
                ans /= x;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        LT_50 lt = new LT_50();
        double x = 2.00000;
        int n = -2147483648;
        double res = lt.myPow(x, n);
        System.out.println(res);
    }
}

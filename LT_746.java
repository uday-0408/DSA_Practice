
public class LT_746 {

    public int minCostClimbingStairs(int[] cost) {
        int min = 0;
        int n = cost.length;
        int[] dp = new int[n + 1];
        dp[0] = cost[0];
        dp[1] = cost[1];
        for (int i = 2; i < n; i++) {
            System.err.println("i: " + i);
            dp[i] = cost[i] + Math.min(dp[i - 1], dp[i - 2]);
        }
        dp[n] = Math.min(dp[n - 1], dp[n - 2]);
        for (Integer x : dp) {
            System.out.print(x + " ");
        }
        System.out.println();
        return dp[n];
    }

    public static void main(String[] args) {
        LT_746 lt = new LT_746();
        int[] cost = {1, 100, 1, 1, 1, 100, 1, 1, 100, 1};
        System.out.println(lt.minCostClimbingStairs(cost));
    }
}

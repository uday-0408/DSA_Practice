
import java.util.Arrays;
import javax.swing.text.html.HTMLDocument;

public class LT_2140 {

    public long mostPoints(int[][] questions) {
        long[] dp = new long[questions.length];
        Arrays.fill(dp, -1);
        System.out.println(questions.length);
        for (int i = questions.length - 1; i >= 0; i--) {
            int points = questions[i][0];
            int skip = questions[i][1];

            // If solving this question, calculate the next index
            int nextIndex = i + skip + 1;
            dp[i] = Math.max(points + (nextIndex < questions.length ? dp[nextIndex] : 0), (i + 1 < questions.length) ? dp[i + 1] : 0);
            System.out.println(i + " " + points + "-" + skip + " " + dp[i] + " " + (nextIndex < questions.length ? dp[nextIndex] : 0) + " added value:" + (nextIndex < questions.length ? dp[nextIndex] : 0));

        }
        long max = 0;
        for (long x : dp) {
            System.out.print(x + " ");
            max = Math.max(max, x);
        }
        System.out.println();
        return max;
    }

    public static void main(String[] args) {
        LT_2140 lt = new LT_2140();
        int[][] questions = {{21, 5}, {92, 3}, {74, 2}, {39, 4}, {58, 2}, {5, 5}, {49, 4}, {65, 3}};
        System.out.println(lt.mostPoints(questions));
    }
}


import java.util.Arrays;

class Q3 {
// Binary search
    // public long minTime(int[] skill, int[] mana) {
    //     Arrays.sort(skill);
    //     Arrays.sort(mana);
    //     // reverseArray(mana);
    //     long left = 0;
    //     long right = skill[skill.length - 1] * mana[mana.length - 1] * mana.length;
    //     System.out.println(skill[skill.length - 1] + " " + mana[mana.length - 1] + " " + mana.length);
    //     while (left < right) {
    //         long mid = left + (right - left) / 2;
    //         System.out.println(mid + " " + left + " " + right);
    //         if (isPossible(skill, mana, mid)) {
    //             right = mid;
    //         } else {
    //             left = mid + 1;
    //         }
    //     }
    //     return left;
    // }
    // private static boolean isPossible(int[] skill, int[] mana, long T) {
    //     int n = skill.length, m = mana.length;
    //     long[] potionStartTime = new long[mana.length];
    //     for (int j = 0; j < m; j++) { // Process each potion
    //         long startTime = 0; // When potion j starts processing
    //         for (int i = 0; i < n; i++) { // Each wizard processes it in order
    //             startTime = Math.max(startTime, potionStartTime[j]); // Ensure previous wizard finished
    //             long timeTaken = (long) skill[i] * mana[j]; // Time wizard i takes on potion j
    //             if (startTime + timeTaken > T) {
    //                 return false; // If exceeds time limit, return false
    //             }
    //             startTime += timeTaken; // Move to next wizard
    //         }
    //         if (j + 1 < m) {
    //             potionStartTime[j + 1] = startTime; // Next potion starts after this one
    //         }
    //     }
    //     return true; // If all potions were brewed within time T
    // }

    //greedy problem
    public static long minTime(int[] skill, int[] mana) {
        int n = skill.length, m = mana.length;

        // Sort wizards by skill (ascending) and potions by mana (ascending)
        Arrays.sort(skill);
        Arrays.sort(mana);

        long[][] dp = new long[n][m]; // dp[i][j] -> Time when wizard i finishes potion j

        // First wizard processes all potions sequentially
        dp[0][0] = (long) skill[0] * mana[0];

        for (int j = 1; j < m; j++) { // First wizard handles all potions first
            dp[0][j] = dp[0][j - 1] + (long) skill[0] * mana[j];
        }

        // Process potions through all wizards
        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][0] + (long) skill[i] * mana[0]; // First potion through all wizards
            for (int j = 1; j < m; j++) {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + (long) skill[i] * mana[j];
            }
        }

        return dp[n - 1][m - 1]; // Time when last wizard finishes last potion
    }

    public static void main(String[] args) {
        Q3 obj = new Q3();
        int[] skill = {1, 5, 2, 4};
        int[] mana = {5, 1, 4, 2};
        System.out.println(obj.minTime(skill, mana));
    }
}

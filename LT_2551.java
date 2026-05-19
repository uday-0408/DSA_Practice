
// import java.lang.reflect.Array;
import java.util.ArrayList;
// import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LT_2551 {

    public long putMarbles(int[] weights, int k) {
        if (k == 1) {
            return 0; // If k=1, only one partition, so no difference.
        }
        // Step 1: Compute adjacent pair sums
        List<Integer> pairSums = new ArrayList<>();
        for (int i = 0; i < weights.length - 1; i++) {
            pairSums.add(weights[i] + weights[i + 1]);
        }

        // Step 2: Sort the pair sums
        Collections.sort(pairSums);

        // Step 3: Compute minSum and maxSum
        long minSum = 0, maxSum = 0;
        for (int i = 0; i < k - 1; i++) {
            minSum += pairSums.get(i); // Sum of k-1 smallest values
            maxSum += pairSums.get(pairSums.size() - 1 - i); // Sum of k-1 largest values
        }

        // Step 4: Return the difference
        return maxSum - minSum;
    }

    public static void main(String[] args) {
        LT_2551 l = new LT_2551();
        int[] weights = {1, 4, 2, 5, 2};
        int k = 3;
        System.out.println(l.putMarbles(weights, k));
    }
}

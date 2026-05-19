import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class LT_1298 {
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        int n = status.length;
        Queue<Integer> queue = new LinkedList<>();
        for (int x : initialBoxes) {
            queue.offer(x);
        }

        Set<Integer> closed = new HashSet<>();
        int totalCandies = 0;

        while (!queue.isEmpty()) {
            int currentBox = queue.poll();

            if (status[currentBox] == 1) {
                status[currentBox] = 2; // Mark as opened
                totalCandies += candies[currentBox]; // Collect candies

                // Add keys to unlock other boxes
                for (int key : keys[currentBox]) {
                    if (status[key] == 0) {
                        status[key] = 1; // Unlock the key
                        if (closed.contains(key)) {
                            closed.remove(key);
                            queue.offer(key);
                        }
                    }
                }

                // Add contained boxes
                for (int box : containedBoxes[currentBox]) {
                    if (status[box] == 1) {
                        queue.offer(box);
                    } else {
                        closed.add(box);
                    }
                }

            } else {
                closed.add(currentBox); // Not open yet, add to closed set
            }
        }

        return totalCandies;
    }
}

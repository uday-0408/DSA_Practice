import java.util.PriorityQueue;
//use Ai to write the comments
public class LT_1792 {
    /*
     * Problem: Maximize the average pass ratio after assigning extra students.
     * Each class has some students who passed (pass) and total students (total).
     * If we add one "always passing" student to a class:
     *   - pass increases by 1
     *   - total increases by 1
     * We must distribute 'extraStudents' across classes to maximize the average.
     */

    // Helper function: calculates the "gain" in pass ratio 
    // if we add 1 extra passing student to this class.
    private double gain(int pass, int total) {
        // Current ratio = pass / total
        // New ratio after adding = (pass+1) / (total+1)
        // Gain = newRatio - oldRatio
        return (double)(pass + 1) / (total + 1) - (double)pass / total;
    }

    public double maxAverageRatio(int[][] classes, int extraStudents) {
        /*
         * Step 1: Use a max-heap (priority queue).
         * The heap always keeps the class that benefits the most
         * from adding one extra student at the top.
         */
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(gain(b[0], b[1]), gain(a[0], a[1]))
        );

        // Step 2: Push all classes into the priority queue.
        // Each element is {pass, total}
        for (int[] c : classes) {
            pq.offer(new int[]{c[0], c[1]});
        }

        // Step 3: Distribute extra students
        // Always take the class with the biggest "gain" first
        for (int i = 0; i < extraStudents; i++) {
            int[] best = pq.poll(); // Get class with best gain
            best[0] += 1; // Add 1 passing student
            best[1] += 1; // Total students also increase
            pq.offer(best); // Put it back into heap with updated values
        }

        // Step 4: Calculate the final average ratio
        double sum = 0.0;
        while (!pq.isEmpty()) {
            int[] c = pq.poll();
            sum += (double)c[0] / c[1]; // pass / total
        }

        // Step 5: Return average ratio across all classes
        return sum / classes.length;
    }

    // Example test cases
    public static void main(String[] args) {
        LT_1792 obj = new LT_1792();

        // Example 1
        // Classes: [1/2, 3/5, 2/2], extraStudents = 2
        // Best strategy: Assign both extra students optimally
        // Expected output ~0.78333
        int[][] classes1 = {{1,2},{3,5},{2,2}};
        System.out.println(obj.maxAverageRatio(classes1, 2));

        // Example 2
        // Classes: [2/4, 3/9, 4/5, 2/10], extraStudents = 4
        // Expected output ~0.53485
        int[][] classes2 = {{2,4},{3,9},{4,5},{2,10}};
        System.out.println(obj.maxAverageRatio(classes2, 4));
    }
}

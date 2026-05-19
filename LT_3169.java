
import java.util.Arrays;

class LT_3169 {

    public static int countDays(int days, int[][] meetings) {
        // Step 1: Sort meetings based on start time
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        int occupiedDays = 0;
        int prevEnd = 0;

        // Step 2: Merge overlapping intervals and count occupied days
        for (int[] meeting : meetings) {
            int start = meeting[0], end = meeting[1];

            if (start > prevEnd + 1) {  // There is a gap
                occupiedDays += end - start + 1;
            } else {  // Merge overlapping intervals
                occupiedDays += Math.max(0, end - prevEnd);
            }

            prevEnd = Math.max(prevEnd, end);
        }

        // Step 3: Compute available days
        return days - occupiedDays;
    }

    public static void main(String[] args) {
        int days = 10;
        int[][] meetings = {{1, 3}, {2, 4}, {5, 7}};
        System.out.println(countDays(days, meetings));  // Output: 7
    }
}

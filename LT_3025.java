import java.util.Arrays;

public class LT_3025 {

    public int numberOfPairs(int[][] points) {
        int count = 0;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                boolean isIncrease = false;

                // <-- FIX: y comparisons should be '>' not '<' to detect upper-left
                if ((points[j][0] < points[i][0] && points[j][1] > points[i][1]) ||
                    (points[i][0] < points[j][0] && points[i][1] > points[j][1])) {
                    count++;
                    isIncrease = true;
                } else if ((points[j][0] == points[i][0] && points[j][1] > points[i][1]) ||
                           (points[i][0] == points[j][0] && points[i][1] > points[j][1])) {
                    count++;
                    isIncrease = true;
                } else if ((points[j][1] == points[i][1] && points[j][0] > points[i][0]) ||
                           (points[i][1] == points[j][1] && points[i][0] > points[j][0])) {
                    count++;
                    isIncrease = true;
                }

                if (isIncrease) {
                    for (int k = 0; k < points.length; k++) {
                        if (k != i && k != j) {
                            if ((points[k][0] >= Math.min(points[i][0], points[j][0]) &&
                                 points[k][0] <= Math.max(points[i][0], points[j][0])) &&
                                (points[k][1] >= Math.min(points[i][1], points[j][1]) &&
                                 points[k][1] <= Math.max(points[i][1], points[j][1]))) {
                                count--;
                                break;
                            }
                        }
                    }
                }

                System.out.println("Comparing points: " + Arrays.toString(points[i]) + " and " + Arrays.toString(points[j]));
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LT_3025 obj = new LT_3025();
        int[][] points = {{1,1},{2,2},{3,3}};
        System.out.println(obj.numberOfPairs(points));  // now prints: 0
    }
}

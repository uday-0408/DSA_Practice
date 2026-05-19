
import java.util.Arrays;

public class LT_2701 {

    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        Arrays.sort(tasks);
        Arrays.sort(workers);

        int high = Math.min(tasks.length, workers.length);
        int low = 0;
        int mid = 0;

        int assign = 0;
        while (low <= high) {
            mid = (high + low) / 2;
            if (canAssign(mid, tasks, workers, pills, strength)) {
                assign = mid;
                low = mid + 1;
            } else {
                high = mid - 1;  // FIXED
            }
            System.out.println("from maxTaskAssign");
        }
        return assign;
    }

    public boolean canAssign(int mid, int[] tasks, int[] workers, int pills, int strength) {
        int[] tempWorkers = Arrays.copyOf(workers, workers.length);  // Copy to avoid mutation
        int worker_idx = tempWorkers.length - 1;

        for (int i = mid - 1; i >= 0; i--) {
            int curr_task = tasks[i];
            int curr_worker = tempWorkers[worker_idx];

            if (curr_worker < curr_task) {
                if (pills == 0) {
                    return false;
                } else {
                    int minimumUsableWorkerId = getUsableWorkerId(worker_idx, tempWorkers.length - mid, tempWorkers, curr_task - strength);  // FIXED
                    if (minimumUsableWorkerId == -1) {
                        return false;
                    } else {
                        tempWorkers[minimumUsableWorkerId] = Integer.MIN_VALUE;  // mark used
                        pills--;
                    }
                }
            } else {
                worker_idx--;
            }
            System.out.println("from canAssign");
        }
        return true;
    }

    public int getUsableWorkerId(int high, int low, int[] workers, int task) {
        int id = -1;
        while (low <= high) {  // FIXED: should be <=
            int mid = (high + low) / 2;
            if (workers[mid] >= task) {
                id = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
            System.out.println("from getUsableWorkerId");
        }
        return id;
    }

    static public int maxTaskAssign_ans(int[] tasks, int[] workers, int pills, int strength) {
        int n = tasks.length, m = workers.length;
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int res = 0, start = 1, end = n;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            boolean ok = solve(tasks, workers, mid, m, pills, strength);
            if (ok) {
                res = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return res;
    }

    static private boolean solve(int[] t, int[] w, int k, int m, int pills, int strength) {
        if (k > m) {
            return false;
        }

        int[] tasksK = new int[k];
        int[] workersK = new int[k];
        for (int i = 0; i < k; i++) {
            tasksK[i] = t[i];
        }
        for (int i = 0; i < k; i++) {
            workersK[i] = w[m - k + i];
        }

        for (int i = k - 1; i >= 0 && pills > 0; i--) {
            if (tasksK[i] > workersK[i]) {
                tasksK[i] -= strength;
                pills--;
            }
        }

        Arrays.sort(tasksK);
        for (int i = 0; i < k; i++) {
            if (workersK[i] < tasksK[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        LT_2701 lt = new LT_2701();
        int tasks[] = {5181, 2717, 7678, 7730, 5931, 8066, 2266, 5873, 3645, 6636, 3308, 2848, 2082, 7158, 5398, 4030, 4942, 1723, 6614, 5165, 8086, 7526, 9503, 2051, 5305, 6606, 7514, 5078, 1149, 5782, 4717, 5969, 4966, 1292, 4370, 3863, 4111, 1140, 2980, 5295, 5347, 8700, 2833, 6750, 2352, 7604, 6305, 2697, 7501, 7719, 7955, 7901, 1779, 6850, 6456, 1040, 9230, 2712, 8129, 9875, 9385, 1814, 8167, 2960, 9191, 3588, 7339, 2255, 5314, 2873, 3294, 5375, 6745, 5984, 9717, 4983, 2558, 8075, 7988, 6490, 4499, 7236, 2097, 8097, 2923, 2972, 8609, 8993, 6354, 6502, 3340, 1666, 1281, 9703, 8869, 5274, 8150, 5270, 3437, 3171, 7423, 5865, 1995, 7002, 8550, 9908, 7114, 8777, 1250, 5855, 3501, 9316, 5380, 3877};
        int workers[] = {2167, 4646, 1582, 1102, 2113, 1258, 4341, 3193, 3136, 4096, 3311, 1501, 3499, 1815, 1282, 4914, 772, 4785, 2632, 1223, 3479, 3010, 3505, 1613, 4257, 1192, 2918, 2664, 4274, 4036, 1039, 1250, 4713, 3443, 4514, 4117, 3400, 3825, 1782, 3552, 2386, 865, 2290, 3618, 793, 1297, 908, 2187, 3273, 4531, 3859, 605, 4274, 3951, 583, 1135, 2802, 3585, 727, 2359, 4011, 4071, 2035, 4775, 764, 4702, 2050, 3304, 3876, 3772, 4946, 4371, 1993, 4746, 1124, 1221, 1368, 831, 2337, 506, 951, 3874, 3094, 2744, 4258, 4704, 3229, 1015, 4876, 1893, 3098, 4464, 4189, 4201, 3986, 3673, 4126, 2424, 4280, 2780, 1748, 1650, 1591, 753, 3392, 2498, 835, 608, 1746, 1243, 3778, 1382, 4207, 1909, 832, 4501, 781, 1274, 973, 4966, 1873, 2512, 3644, 3244, 1120, 4979, 3945, 1481, 2172, 4410, 3572, 4597, 3414, 4306, 4714, 4047, 3239, 4557, 3226, 3273, 4997, 3374};
        int pills = 139;
        int strength = 2075;
        System.out.println("Hello");
        System.out.println(lt.maxTaskAssign(tasks, workers, pills, strength));  // Expected: 3
    }
}


public class LT_2226 {

    public int maximumCandies(int[] candies, long k) {
        long sum = 0;
        for (int i = 0; i < candies.length; i++) {
            sum += candies[i];
        }
        long l = 0, r = sum;
        if (sum == k) {
            return 1;
        }
        if (sum < k) {
            return 0;
        }
        long ans = 0;
        while (l <= r) {
            long mid = ((l + r) / 2 != 0) ? (l + r) / 2 : 1;
            long count = 0;
            for (int i = 0; i < candies.length; i++) {
                count += (long) (candies[i]) / mid;
            }
            System.out.println("mid: " + mid + " count: " + count);
            if (count >= k) {
                ans = Math.max(ans, mid);
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return (int) ans;
    }

    public static void main(String[] args) {
        LT_2226 lt = new LT_2226();
        int[] candies = {5, 8, 6};
        long k = 3;
        System.out.println(lt.maximumCandies(candies, k));
    }
}

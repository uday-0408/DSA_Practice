
public class LT_875 {

    public int minEatingSpeed(int[] piles, int h) {
        int min = Integer.MAX_VALUE;
        long sum = 0;
        for (int i = 0; i < piles.length; i++) {
            min = Math.min(min, piles[i]);
            // System.out.println("min: " + min + " " + piles[i] + " " + i + " sum: " + sum);
            sum += piles[i];
        }
        long l = 0, r = sum;
        // System.out.println("l: " + l + " " + r);
        while (l <= r) {
            long mid = ((l + r) / 2 != 0) ? (l + r) / 2 : 1;
            long count = 0;
            // System.out.println("mid: " + mid);
            for (int i = 0; i < piles.length; i++) {
                count += (long) (piles[i]) / mid;
                if (((long) (piles[i])) % mid != 0) {
                    count++;
                }
            }
            if (count > h) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return (int) l;
    }

    public static void main(String[] args) {
        LT_875 lt_875 = new LT_875();
        int[] can = {332484035, 524908576, 855865114, 632922376, 222257295, 690155293, 112677673, 679580077, 337406589, 290818316, 877337160, 901728858, 679284947, 688210097, 692137887, 718203285, 629455728, 941802184};
        int h = 823855818;
        System.out.println(lt_875.minEatingSpeed(can, h));
    }
}


import java.util.Hashtable;

public class LT_2206 {

    public boolean divideArray(int[] nums) {
        int n = nums.length;
        Hashtable<Integer, Integer> map = new Hashtable<>();
        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        for (Integer x : map.keySet()) {
            System.out.println(x + " " + map.get(x));
        }
        for (int x : map.keySet()) {
            System.out.println(x);
            if (map.get(x) % 2 != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        LT_2206 lt = new LT_2206();
        int[] nums = {9, 9, 19, 10, 9, 12, 2, 12, 3, 3, 11, 5, 8, 4, 13, 6, 2, 11, 9, 19, 11, 15, 9, 17, 15, 12, 5, 14, 12, 16, 18, 16, 10, 3, 8, 9, 16, 20, 2, 4, 16, 12, 11, 14, 20, 16, 2, 18, 17, 20, 3, 13, 16, 17, 1, 1, 11, 20, 20, 4};
        System.out.println(lt.divideArray(nums));

    }
}

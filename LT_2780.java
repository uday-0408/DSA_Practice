
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class LT_2780 {

    public int minimumIndex(List<Integer> nums) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        HashMap<Integer, Integer> map2 = new HashMap<>();
        for (int x : nums) {
            map1.put(x, map1.getOrDefault(x, 0) + 1);
        }
        System.out.println(map1);
        for (int i = 0; i < nums.size(); i++) {
            int num = nums.get(i);
            int fre = map2.getOrDefault(num, 0) + 1;
            map2.put(num, fre);
            System.out.println(num + " fre:" + fre + " i:" + i + " other fre:" + (map1.get(num) - (fre + 1)) + " needed fre:" + ((nums.size() - i) / 2));
            if (fre > (i + 1) / 2) {
                int other_fre = map1.get(num) - (fre);
                if (other_fre > (nums.size() - i - 1) / 2) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        LT_2780 lt = new LT_2780();
        Integer[] arr = {7, 3, 3, 3, 3, 3, 2, 2, 3, 3};
        List<Integer> nums = Arrays.asList(arr);
        System.out.println(lt.minimumIndex(nums));
    }
}

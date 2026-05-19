import java.util.*;

public class LT_2845 {
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
        int n = nums.size();
        int[] count = new int[n + 1]; // count[i] = number of matches in nums[0..i-1]

        // Build prefix array
        for (int i = 1; i <= n; i++) {
            count[i] = count[i - 1] + ((nums.get(i - 1) % modulo == k) ? 1 : 0);
        }

        Map<Integer, Long> freq = new HashMap<>();
        freq.put(0, 1L); // We consider 0 prefix count with frequency 1

        long result = 0;
        for (int i = 1; i <= n; i++) {
            int prefix = count[i];
            int want = (prefix - k + modulo) % modulo;

            result += freq.getOrDefault(want, 0L);

            int modVal = prefix % modulo;
            freq.put(modVal, freq.getOrDefault(modVal, 0L) + 1);
        }

        return result;
    }

    public List<Integer> arrayToList(int[] nums) {
        List<Integer> l = new ArrayList<>();
        for (int i : nums) l.add(i);
        return l;
    }

    public static void main(String[] args) {
        LT_2845 lt = new LT_2845();
        int[] nums = {3, 1, 9, 6};
        int modulo = 3;
        int k = 0;
        System.out.println(lt.countInterestingSubarrays(lt.arrayToList(nums), modulo, k));
    }
}

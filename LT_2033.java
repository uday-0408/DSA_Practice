
import java.util.Arrays;

class LT_2033 {

    public int minOperations(int[][] grid, int x) {
        int[] nums = new int[grid.length * grid[0].length];
        int idx = 0;
        for (int x1[] : grid) {
            for (int y : x1) {
                nums[idx++] = y;
            }
        }
        int min = Integer.MAX_VALUE;
        Arrays.sort(nums);
        for (int x1 : nums) {
            System.out.print(x1 + " ");
        }
        System.out.println();
        System.out.println("nums length " + nums.length + " " + (nums.length / 2));
        if ((nums.length) % 2 != 0) {
            min = Math.min(min, minOpe(nums, nums[(nums.length / 2)], x));
            System.out.println(nums[nums.length / 2 + 1] + " " + minOpe(nums, nums[nums.length / 2 + 1], x));
        } else {
            min = Math.min(min, minOpe(nums, nums[nums.length / 2], x));
            min = Math.min(min, minOpe(nums, nums[nums.length / 2 - 1], x));
            // System.out.println(nums[nums.length / 2] + " " + minOpe(nums, nums[nums.length / 2], x));
            // System.out.println(nums[nums.length / 2 - 1] + " " + minOpe(nums, nums[nums.length / 2 - 1], x));

        }
        return min;
    }

    public int minOpe(int[] nums, int median, int x) {
        int count = 0;
        System.out.println("In minOpe " + median + " x " + x);
        for (int num : nums) {
            int diff = Math.abs(num - median);
            // System.out.println(num + " " + diff);
            if (diff % x == 0) {
                count += diff / x;
                System.out.println("count " + count + " median " + median + " diff " + diff + " num " + num);
                // System.out.println("count " + count + " " + (x - num % x) + " for number " + num);
            } else {
                System.out.println(" Problem detected");
                return -1;// return -1
            }
        }
        System.out.println("Out of minOpe");
        return count;
    }

    public static void main(String[] args) {
        LT_2033 lt = new LT_2033();
        // int[][] grid = {{980, 476, 644, 56}, {644, 140, 812, 308}, {812, 812, 896, 560}, {728, 476, 56, 812}};
        // int x = 84;
        int[][] grid = {{529, 529, 989}, {989, 529, 345}, {989, 805, 69}};
        int x = 92;
        System.out.println(lt.minOperations(grid, x));
    }
}

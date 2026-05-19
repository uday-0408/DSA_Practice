
class LT_334 {

    public boolean increasingTriplet1(int[] nums) {
        int left = 0;
        while (left < nums.length - 2) {
            int right = left + 1;
            while (right < nums.length - 1) {
                System.out.println("from inside second while left " + nums[left] + " right1 " + nums[right]);
                if (nums[right] > nums[left]) {
                    int right2 = right + 1;
                    while (right2 < nums.length) {
                        System.out.println("from inside third while left " + nums[left] + " right1 " + nums[right] + " right2 " + nums[right2]);
                        if (nums[right2] > nums[right]) {
                            return true;
                        }
                        right2++;
                    }
                }
                right++;
            }
            left++;
        }
        return false;
    }

    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int n : nums) {
            if (n <= first) {
                first = n;
            } else if (n <= second) {
                second = n;
            } else {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        LT_334 lt = new LT_334();
        int[] nums = {2, 7, 3, 1, 5, 4, 6};
        System.out.println(lt.increasingTriplet(nums));
    }
}

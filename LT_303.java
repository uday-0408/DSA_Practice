
class NumArray1 {

    int[] arr;

    public void NumArray(int[] nums) {
        arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        };
    }

    public int sumRange(int left, int right) {
        int[] arr = this.arr;
        int sum = 0;
        while (left <= right) {
            sum += arr[left++];
        }
        return sum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */

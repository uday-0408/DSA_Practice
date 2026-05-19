class Solution_167 {
    public int[] twoSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            int start = i + 1; // Search in the range after `i`
            int end = numbers.length - 1;
            int diff = target - numbers[i]; // Correctly calculate the required difference

            // Perform binary search
            while (start <= end) {
                int mid = (start + end) / 2;
                if (numbers[mid] == diff) {
                    // Return 1-based indices as required by the problem
                    return new int[]{i + 1, mid + 1};
                } else if (numbers[mid] < diff) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        // Return [-1, -1] if no solution exists
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] num = {-1,0};
        int[] ans = new Solution_167().twoSum(num, -1);
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}

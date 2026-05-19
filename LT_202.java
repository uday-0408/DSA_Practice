class Solution_202 {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        // Loop until slow and fast meet or slow becomes 1 (happy number)
        while (fast != 1 && fast != 4) { 
            // Move slow pointer 1 step
            slow = sumOfSquares(slow);

            // Move fast pointer 2 steps
            fast = sumOfSquares(sumOfSquares(fast));

            // If slow and fast meet, there's a cycle (not a happy number)
            if (slow == fast) {
                return false;
            }
        }

        return fast == 1; // If fast reaches 1, it's a happy number
    }

    // Inline method for sum of squares (used within the loop)
    public int sumOfSquares(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(new Solution_202().isHappy(19));  // Test with 19 (happy)
        System.out.println(new Solution_202().isHappy(2));   // Test with 2 (non-happy)
    }
}

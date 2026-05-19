class Solution_1652{
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] ans = new int[n];

        if (k == 0) {
            return ans; // Return an array of zeros if k is 0
        }

        // Handle positive k
        if (k > 0) {
            // Initialize the first sum
            for (int i = 1; i <= k; i++) {
                ans[0] += code[i]; // Sum the first k elements
            }

            // Use sliding window to compute the rest
            for (int i = 1; i < n; i++) {
                // Slide the window by subtracting the element going out and adding the new element coming in
                ans[i] = ans[i - 1] - code[i] + code[(i + k) % n];
            }
        } else { // Handle negative k
            k = -k; // Make k positive for easier handling
            // Initialize the first sum
            for (int i = 0; i < k; i++) {
                ans[0] += code[n - 1 - i]; // Sum the last k elements
            }

            // Use sliding window to compute the rest
            for (int i = 1; i < n; i++) {
                // Slide the window by subtracting the element going out and adding the new element coming in
                ans[i] = ans[i - 1] - code[(i - 1 + k) % n] + code[i - 1];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int code[]={5,7,1,4};
        int k=3;
        int ans[]=new Solution_1652().decrypt(code, k);
        for(int x:ans){
            System.out.print(x+" ");
        }
    }
}
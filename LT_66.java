class Solution_66{
   
    public int[] plusOne(int[] digits) {
        // Traverse the array from the last digit backwards
        for (int i = digits.length - 1; i >= 0; i--) {
            // If current digit is less than 9, just increment it and return the result
            if (digits[i] < 9) {
                digits[i]++;
                return digits;  // Early return as no further carry is needed
            }
            // If current digit is 9, set it to 0 and propagate the carry to the next significant digit
            digits[i] = 0;
        }
        
        // If we reached here, all digits were 9, so we need an extra place for the carry
        int[] result = new int[digits.length + 1];
        result[0] = 1;  // The carry causes an additional most significant digit
        return result;
    }
    
}
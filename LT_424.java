public class LT_424 {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int maxLength = 0;
        int[] freq = new int[26];  // NEW
        int maxFreq = 0;           // NEW
        for(int right=0;right<s.length();right++){
            freq[s.charAt(right)-'A']++;
            int window=right-left+1;
            maxFreq=Math.max(maxFreq, freq[s.charAt(right)-'A']);
            if(window-maxFreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            window=right-left+1;
            maxLength=Math.max(maxLength,window);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        LT_424 solution = new LT_424();
        String str = "AABABBA";
        System.out.println(solution.characterReplacement(str, 1));
    }
}

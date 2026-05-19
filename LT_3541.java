public class LT_3541 {
    public int maxFreqSum(String s) {
        int [] freq=new int[26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        int maxVowelFreq=Math.max(freq[0], Math.max(freq[4], Math.max(freq[8], Math.max(freq[14], freq[20]))));
        int maxConsonantFreq=0;
        for(int i=0;i<26;i++){
            if(i!=0 && i!=4 && i!=8 && i!=14 && i!=20){
                maxConsonantFreq=Math.max(maxConsonantFreq,freq[i]);
            }
        }
        return maxVowelFreq+maxConsonantFreq;
    }
    public static void main(String[] args) {
        LT_3541 lt = new LT_3541();
        String s = "leetcode";
        System.out.println(lt.maxFreqSum(s));
    }
}

class LT_1456 {
    public int maxVowels(String s, int k) {
        int max_vowels=0;
        int vowels=0;
        // if(s.length()<k) return 0;
        String sub_str=s.substring(0,k);
        for(int i=0;i<sub_str.length();i++){
            if(sub_str.charAt(i)=='a' || sub_str.charAt(i)=='e' || sub_str.charAt(i)=='i' || sub_str.charAt(i)=='o' || sub_str.charAt(i)=='u') vowels++;
        }
        System.out.println("sub_str : "+sub_str+" vowels: "+vowels);  
        max_vowels=vowels;
        for(int i=k;i<s.length();i++){
            int count=vowels;
            if(sub_str.charAt(0)=='a' || sub_str.charAt(0)=='e' || sub_str.charAt(0)=='i' || sub_str.charAt(0)=='o' || sub_str.charAt(0)=='u') {
                count--;
            }
            if(s.charAt(k)=='a' || s.charAt(k)=='e' || s.charAt(k)=='i' || s.charAt(k)=='o' || s.charAt(k)=='u') {
                count++;
            }
            sub_str=sub_str.substring(1)+s.charAt(i);
            max_vowels=Math.max(max_vowels,count);
            vowels=count;
            System.out.println("sub_str : "+sub_str+" vowels: "+vowels+" max_vowels: "+max_vowels+" i: "+i);
        }
        return max_vowels;
    }
    public static void main(String[] args) {
        LT_1456 lt = new LT_1456();
        System.out.println(lt.maxVowels("abciiidef", 3));
    }
}
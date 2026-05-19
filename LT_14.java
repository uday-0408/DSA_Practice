class Solution_14{
    public String longestCommonPrefix(String[] strs) {
        String longestPre="";
        int count=0;
        for (String x : strs) {
           if(count==0){
            longestPre=x;
            count++;
            continue;
           }
           int index=0;
           while(index<x.length() && index< longestPre.length() && x.charAt(index)==longestPre.charAt(index)){
                index++;
           }
           longestPre=longestPre.substring(0, index);
        }
        return longestPre;
    }
    public static void main(String[] args) {
        String[] temp={"ab", "a"};
        System.out.println(new Solution_14().longestCommonPrefix(temp));
    }
}
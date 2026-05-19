class Solution_5{
    public String longestPalindrome(String s) {
        int n=s.length();
        String ans="";
        for(int i=0;i<n;i++){
            int left=i;
            int right=i;
            
            while((left>=0 && right<n)  && (s.charAt(left)==s.charAt(right))){
                // temp=s.charAt(left)+temp+s.charAt(right);
                left--;
                right++;
            }
            if((right-left-1)>ans.length()){
                ans=s.substring(left+1, right);
            }
            left=i-1;
            right=i;
            while((left>=0 && right<n)  && (s.charAt(left)==s.charAt(right))){
                // temp=s.charAt(left)+temp+s.charAt(right);
                left--;
                right++;
            }
            // System.out.println(s.substring(left+1, right)+" "+left+" "+right);;
            if((right-left-1)>ans.length()){
                ans=s.substring(left+1, right);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s="cbbd";
        System.out.println(new Solution_5().longestPalindrome(s));
    }
}
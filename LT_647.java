class Solution_647{
    public int countSubstrings(String s) {
        int n=s.length();
        String ans="";
        int count=0;
        for(int i=0;i<n;i++){
            int left=i;
            int right=i;
            int flag=0;
            while((left>=0 && right<n)  && (s.charAt(left)==s.charAt(right))){
                // temp=s.charAt(left)+temp+s.charAt(right);
                left--;
                right++;
                count++;
            }
            if(left!=i && right!=i){
                flag++;
            }
           
            left=i;
            right=i+1;
            while((left>=0 && right<n)  && (s.charAt(left)==s.charAt(right))){
                // temp=s.charAt(left)+temp+s.charAt(right);
                left--;
                right++;
                count++;
            }
            
            // System.out.println(s.substring(left+1, right)+" "+left+" "+right);;
            
        }
        return count;
    }
    public static void main(String[] args) {
        String s="abc";
        System.out.println(new Solution_647().countSubstrings(s));
    }
}
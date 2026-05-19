class Solution_392{
    public boolean isSubsequence(String s, String t) {
        int sindex=0;
        int tindex=0;
        int count=s.length();
        while(sindex<s.length() && tindex<t.length()){
            if(s.charAt(sindex)==t.charAt(tindex)){
                System.out.print(s.charAt(sindex)+" ");
                count--;
                sindex++;
            }
            // sindex++;
            tindex++;
        }
        return (count==0)?true:false;
    }
    public static void main(String[] args) {
        String s="abc";
        String t="ahbgdc";
        System.out.println(new Solution_392().isSubsequence(s, t));
    }
}
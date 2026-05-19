class Solution_1143{
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp=new int[text1.length()+1][text2.length()+1];
        for(int i=0;i<1;i++){
            for(int j=0;j<text2.length();j++){
                dp[i][j]=0;
            }
        }
        for(int i=1;i<text1.length()+1;i++){
            for(int j=1;j<text2.length()+1;j++){
                char temp1=text1.charAt(i-1);
                char temp2=text2.charAt(j-1);
                if(temp1==temp2){
                    dp[i][j]=dp[i-1][j-1]+1;
                }else{
                    dp[i][j]=Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        new Solution_1143().print(dp);
        System.out.println();
        return dp[text1.length()][text2.length()];
    }
    public void print(int[][] arr){
        for(int[] x:arr){
            for(int y:x){
                System.out.print(y+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        String text1="abcde";
        String text2="ace";
        System.out.println(new Solution_1143().longestCommonSubsequence(text1, text2));
    }
}
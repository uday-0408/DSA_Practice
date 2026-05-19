class Solution_91{
    public int numDecodings(String s) {
        if(s.charAt(0)=='0'){
            return 0;
        }
        int ans[]=new int[s.length()+1];
        ans[0]=1;
        char last=s.charAt(0);
        if(Integer.valueOf(last)!=0){
            ans[1]=1;
        }
        for(int i=1;i<s.length();i++){
            char current=s.charAt(i);
            int val=0;
            if(current!='0'){
                val+=ans[i];
            }
            if(Integer.valueOf(""+last+current)>=10 && Integer.valueOf(""+last+current)<=26){
                // System.out.println(" valueOf : "+Integer.valueOf(last+current));
                val+=ans[i-1];
            }
            // System.out.println(" valueOf : "+Integer.valueOf(last+current)+"last  : "+last+" current : "+current+" "+(""+last+current));
            last=current;
            ans[i+1]=val;
            // System.out.print(val+" ");
        }
        // System.out.println();
        return ans[s.length()];
    }
    public static void main(String[] args) {
        String s="226";
        System.out.println(new Solution_91().numDecodings(s));
    }
}
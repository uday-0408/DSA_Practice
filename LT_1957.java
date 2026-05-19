class Solution_1957{
    public String makeFancyString(String s) {
        char pre=s.charAt(0);
        int frequency=1;
        String ans=""+s.charAt(0);
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==pre){
                frequency++;
            }else{
                pre=s.charAt(i);
                frequency=1;
            }
            if(frequency<3){
                ans+=(s.charAt(i));
            }
        }
        return  ans;
    }
    public static void main(String[] args) {
        System.out.println(new Solution_1957().makeFancyString("IIIIHIIIIIIIII"));
    }
}
class Solution_2914{
    public int minChanges(String s) {
        int changecount=0;
        for(int i=0;i<s.length();i++){
            if(i%2!=0 && (s.charAt(i-1)!=s.charAt(i))){
                changecount++;
            }
        }
        return changecount;
    }
    public static void main(String[] args) {
        System.out.println(new Solution_2914().minChanges("10010110"));
    }
}
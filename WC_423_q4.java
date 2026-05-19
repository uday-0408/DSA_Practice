class Solution_WC_423_q4{
    public int countKReducibleNumbers(String s, int k) {
        int num=0;
        int count=0;
        for(int i=s.length();i>=0;i--){
            num+=Math.pow(2, s.length()-i);
        }
    }
}
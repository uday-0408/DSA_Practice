public class LT_1317 {

   public int[] getNoZeroIntegers(int n) {
        int ans[]=new int[2];
        for(int i=1;i<=n-1;i++){
            System.out.println(i+" "+(n-i));
            if(i+(n-i)==n && !hasZero(i) && !hasZero(n-i)){
                ans[0]=i;
                ans[1]=n-i;
                return ans;
            }
        }
        ans[0]=-1;
        ans[1]=-1;
        return ans;
    }
    private boolean hasZero(int n){
        while(n>0){
            if(n%10==0){
                return true;
            }
            n=n/10;
        }
        return false;
    }
    public static void main(String[] args) {
        LT_1317 lt=new LT_1317();
        int n=2;
        int[] ans=lt.getNoZeroIntegers(n);
        System.out.println(ans[0]+","+ans[1]);
    }
}
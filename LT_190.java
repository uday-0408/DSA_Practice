

public class LT_190 {
    public int reverseBits(int n) {
        long reversed = 0;
        String bin = "";
        while(n>0){
            System.out.println(bin+" "+n+" "+(n%2));
            bin+=(n%2);
            n/=2;
        }
        long ans=0;
        if(bin.length()<32){
            int diff = 32-bin.length();
            for(int i=0;i<diff;i++){
                bin+='0';
            }
        }
        for(int i=bin.length()-1;i>=0;i--){
            if(bin.charAt(i)=='1'){
                ans+=Math.pow(2, (bin.length()-1-i));
            }
            System.out.println("ans: "+ans+" add: "+(Math.pow(2, (bin.length()-1-i))));
        }
        System.out.println("BIN: "+bin+" ANS: "+ans);
        return (int) ans;
    }
    public static void main(String[] args) {
        LT_190 obj = new LT_190();
        int n=43261596;
        System.out.println(obj.reverseBits(n)); // Example input
    }
}

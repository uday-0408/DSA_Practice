
// import java.lang.classfile.constantpool.IntegerEntry;

class Solution_2275{
    public int[] largestCombination(int[] candidates) {
        int[] bit=new int[24];
        for(int i=0;i<candidates.length;i++){
            String binary=Integer.toBinaryString(candidates[i]);
            System.out.println(binary);
            for(int j=binary.length()-1;j>=0;j--){
                if(binary.charAt(j)=='1'){
                    bit[binary.length()-1-j]++;
                }
            }
        }
        int count=0;
        for (int x : bit) {
            if(x!=0 && x!=1){
                count=Math.max(count,x);
            }
        }
        return bit;
    }
    // static String findbit(int num){
    //     String binary = Integer.toBinaryString(num);
    // }
    public static void main(String[] args) {
        // System.out.println(1 & 3);
        int[] can={10000000};
        int[] ans=new Solution_2275().largestCombination(can);
        for(int x:ans){
            System.out.print(x+" ");
        }
    }
}
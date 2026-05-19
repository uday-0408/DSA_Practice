public class LT_3516 {
    public int findClosest(int x, int y, int z) {
        int a=Math.abs(x-z);
        int b=Math.abs(z-y);
        if(a<b){
            return 1;
        }else if(a>b){
            return 2;
        }else{
            return 0;
        }
    }
}

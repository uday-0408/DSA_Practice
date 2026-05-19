public class LT_42 {
    public int trap(int[] height) {
        int amount=0;
        int left=0;
        int temp[]=new int[height.length];
        for(int i=0;i<height.length;i++){
            left=Math.max(left,height[i]);
            temp[i]=left;
        }
        for(int x:temp){
            System.out.print(x+" ");
        }
        return amount;
    }
    public static void main(String[] args) {
        LT_42 lt=new LT_42();
        int nums[]={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(lt.trap(nums));
    }
}

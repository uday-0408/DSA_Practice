 class LT_11 {
    public int maxArea(int[] height) {
        int left=0,right=height.length-1;
        int maxArea=0;
        while(left<right){
            int h=Math.min(height[left],height[right])*(right-left);
            System.out.println("Height: "+h+" Left: "+left+" Right: "+right);
            maxArea=Math.max(maxArea,h);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
    public static void main(String[] args) {
        LT_11 l=new LT_11();
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(l.maxArea(height));
    }
}

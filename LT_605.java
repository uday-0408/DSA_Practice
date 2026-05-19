class Solution_605{
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        // if(flowerbed.length==1){
        //     return (flowerbed[0]==0)?
        // }
        int index=0;
        int count=0;
        if(flowerbed.length==1){
            if(flowerbed[0]==0){
                count++;
            }else{
                // count--;
            }
        }
        while(index<flowerbed.length-1 && count<n){
            if(index==0){
                if(flowerbed[index]==0 && flowerbed[index+1]==0){
                    count++;
                    index+=2;
                    continue;
                }
            }
            if(flowerbed[index]==0){
                if(flowerbed[index-1]==0 && flowerbed[index+1]==0){
                    count++;
                    index+=2;
                    continue;
                }
            }
            if(index==flowerbed.length-2 && flowerbed[flowerbed.length-1]==0){
                if(flowerbed[index]==0){
                    count++;
                }
            }
            index++;
        }
        // System.out.println(count);
        // System.out.println((count>n));
        return (count==n)?true:false;
    }
    public static void main(String[] args) {
        int[] flowerbed = {1};
        System.out.println(new Solution_605().canPlaceFlowers(flowerbed, 0));
    }
}
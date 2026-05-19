class Solution_122{
    public int maxProfit(int[] prices) {
        int low=0;
        int high=0;
        int maxProfit=0;
        // while(high<prices.length){
        //     if(prices[high]>prices[low]){
        //         // maxProfit=Math.max(maxProfit,prices[high]-prices[low]);
        //         maxProfit+=prices[high]-prices[low];
        //         System.out.println(maxProfit);
        //         low=high;
        //     }
        //     System.out.println("HiGh : "+prices[high]+" LOW : "+prices[low]);
        //     high++;
        // }
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                maxProfit+=prices[i]-prices[i-1];
            }
        }
        return  maxProfit;
    }
    public static void main(String[] args) {
        int[] prices={7,1,5,3,6,4};
        System.out.println(new Solution_122().maxProfit(prices));
    }
}
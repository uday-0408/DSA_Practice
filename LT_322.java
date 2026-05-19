class Solution_322{
    public int coinChange(int[] coins, int amount) {
        if(amount<1){
            return 0;
        }
        int []memo=new int[amount+1];
        memo[0]=0;
        for(int i=1;i<=amount;i++){
            memo[i]=Integer.MAX_VALUE;
            for(int x:coins){
                if(x<=i){
                    memo[i]=Math.min(memo[i],memo[i-x]+1);
                }
            }
        }
        for (int x : memo) {
            System.out.print(x+" ");
        }
        System.out.println();
        if(memo[amount]==Integer.MAX_VALUE){
            return -1;
        }else{
            return memo[amount];
        }
    }
    public static void main(String[] args) {
        int[] coins={1,2,5};
        int amount=11;
        System.out.println(new Solution_322().coinChange(coins, amount));
    }
}
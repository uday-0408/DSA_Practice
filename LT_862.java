class Solution_862{
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        int minLength=Integer.MAX_VALUE;
        // for(int i=1;i<=n;i++){
        //     int sum = 0;
        //     // System.out.println("I : "+i+" ||");
        //     for(int start=0;start<n-i+1;start++){
        //         if(start==0){
        //             int index=0;
        //             while(index<=start+i-1){
        //                 sum+=nums[index];
        //                 index++;
        //             }
        //             if(sum>=k){
        //                 minLength=Math.min(i, minLength);
        //                 break;
        //             }
        //             // System.out.println("sum : "+sum);
        //         }else{
        //             sum-=nums[start-1];
        //             sum+=nums[start+i-1];
        //             if(sum>=k){
        //                 minLength=Math.min(i, minLength);
        //             }
        //         }
        //         // System.out.println(start+" "+(start+i-1)+" "+sum);
        //     }
        // }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        // for(long x:prefix){
        //     System.out.print(x+" ");
        // }
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++){
                if(prefix[j]-prefix[i-1]>=k){
                    // System.out.println();
                    // System.out.println("Presum : "+(prefix[j]-prefix[i-1]));
                    minLength=Math.min(j-i+1, minLength);
                    continue;
                }
            }
        }
        // System.out.println();

        return (minLength==Integer.MAX_VALUE)?-1:minLength;
        
    }
    public static void main(String[] args) {
        int nums[]={84,-37,32,40,95};
        int k=167;
        System.out.println(new Solution_862().shortestSubarray(nums,k));
    }
}
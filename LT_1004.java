class LT_1004 {
    public int longestOnes1(int[] nums, int k) {
        int[] idx=new int[k+2];
        // boolean[] f=new boolean[k+2];
        int current_idx=0;
        int n=nums.length;
        int max_len=0;
        int prev_idx=0;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                if(current_idx<k+2){
                    idx[current_idx]=i;
                    current_idx++;
                }else{
                    break;
                }
            }
        }
        for(int i=idx[k-1]+1;i<n;i++){
            if(nums[i]==0){
                prev_idx=idx[0];
                for(int j=0;j<k-1+2;j++){
                    idx[j]=idx[j+1];
                }
                idx[k-1+2]=i;
                max_len=Math.max(max_len, i-prev_idx);
                System.out.println("i: "+i+" prev_idx: "+prev_idx+" max_len: "+max_len);
            }
        }
        for(int x:idx){
            System.out.print(x+" ");
        }
        System.out.println();
        return max_len;
    }
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int maxLength=0;
        int flips=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) flips++;
            if(flips>k){
                while(left<i && nums[left]!=0){
                    left++;
                }
                left++;
                flips--;
            }
            maxLength=Math.max(maxLength, i-left+1);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        LT_1004 lt = new LT_1004();
        int []nums={1,1,1,0,0,0,1,1,1,1,0};
        int k=2;
        System.out.println(lt.longestOnes(nums, k));
    }
}
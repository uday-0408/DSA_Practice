class Solution_3097{
    public int minimumSubarrayLength(int[] nums, int k) {
        if(k == 0) {
            return 1;
        }

        int n = nums.length;
        int ans = n + 1;
        int l = 0;
        int[] bits = new int[32];

        for(int r = 0; r < n; r++) {
            int temp = 0;
            for(int i = 0; i < 32; i++) {
                if((nums[r] & (1 << i)) != 0)
                    bits[i]++;
                if(bits[i] != 0)
                    temp |= (1 << i);
            }

            if(temp >= k)
                ans = Math.min(ans, r - l + 1);
            
            while(temp >= k) {
                temp = 0;
                for(int i = 0; i < 32; i++) {
                    if((nums[l] & (1 << i)) != 0)
                        bits[i]--;
                    if(bits[i] != 0)
                        temp |= (1 << i);
                }

                l++;
                
                if(temp >= k) {
                    ans = Math.min(ans, r - l + 1);
                }
            }
        }


        if(ans == n + 1) return -1;

        return ans;
    }
}

class Solution {
    public int[] sortByBits(int[] arr) {
        
    }
    static int findsetbit(int nums){
        int count = 0;
        while(nums > 0){
            if(nums%2==1){
                count++;
            }
            nums=nums/2;
        }
        return count;
    }
}
//Longest Sub-Array with Sum K
// Given an array arr[] containing integers and an integer k, your task is to find the length of the longest subarray where the sum of its elements is equal to the given value k. It is guaranteed that a valid subarray exists.
import java.util.Hashtable;
class Solution_G1{
    public int lenOfLongestSubarr(int[] arr, int k) {
        // code here
        Hashtable<Integer,Integer> ht=new Hashtable<>();
        int curSum=0;
        int maxLen=0;
        for(int i=0;i<arr.length;i++){
            curSum+=arr[i];
            
            if (curSum == k) {
                maxLen = i + 1;
            }

            if (ht.containsKey(curSum - k)) {
                maxLen = Math.max(maxLen, i - ht.get(curSum - k));
            }

            if (!ht.containsKey(curSum)) {
                ht.put(curSum, i);
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        int arr[]={1,4,3,3,5,5};
        int k=16;
        // int arr[]={1,2,3,4,5};
        // int k=9;
        System.out.println(new Solution_G1().lenOfLongestSubarr(arr, k));
    }
}
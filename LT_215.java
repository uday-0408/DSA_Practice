
import java.util.PriorityQueue;

class Solution_215{
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            minHeap.add(nums[i]);
        }
        int i=0;
        while(i<(nums.length-k)){
            minHeap.poll();
            i++;
        }
        return minHeap.peek();
    }
    public static void main(String[] args) {
        int []nums={3,2,3,1,2,4,5,5,6};
        System.out.println(new Solution_215().findKthLargest(nums, 4));
    }
}
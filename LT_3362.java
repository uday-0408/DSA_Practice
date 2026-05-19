
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class LT_3362 {

    public int maxRemoval(int[] nums, int[][] queries) {
        PriorityQueue<Integer> usedQuery = new PriorityQueue<>();
        PriorityQueue<Integer> availableQuery = new PriorityQueue<>(Collections.reverseOrder());
        Arrays.sort(queries, (a, b) -> Integer.compare(a[0], b[0]));

        int queryPos=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            while(queryPos<queries.length && queries[queryPos][0]==i){
                availableQuery.add(queries[queryPos][1]);
                queryPos++;
            }
            nums[i]-=(usedQuery.size());
            
            while(!availableQuery.isEmpty() && nums[i]>0 && availableQuery.peek()>=i){
                nums[i]-=1;
                usedQuery.add(availableQuery.poll());
                count++;
            }
            if(nums[i]>0){
                return -1;
            }

            while(!usedQuery.isEmpty() && usedQuery.peek()==i){
                usedQuery.poll();
            }
        }
        return queries.length-count;
    }
    public static void main(String[] args) {
        LT_3362 lt = new LT_3362();
        int[] nums = {1,1,1,1};
        int[][] queries = {{1,3},{0,2},{1,3},{1,2}};
        System.out.println(lt.maxRemoval(nums, queries)); // Output: 1
    }
}

import java.util.*;
//     public int longestSquareStreak(int[] nums) {
//         int streak=1;
//         int temp_sort=0;
//         for(int i=0;i<nums.length;i++){
//             for (int j=i+1;j<nums.length;j++){
//                 if(nums[i]>nums[j]){
//                     int temp=nums[i];
//                     nums[i]=nums[j];
//                     nums[j]=temp;
//                     temp_sort++;
//                 }
//             }
//             if(temp_sort!=0){
//                 break;
//             }
//         }
//         for (int i = 0; i < nums.length; i++) {
//             System.out.print(nums[i]+" ");
//         }
//         System.out.println();
//         HashSet<Integer> hs=new HashSet<>();
//         hs.add(nums[0]);
//         for (int i = 0; i < nums.length; i++){  
//             if(i==0){
//                 hs.add(nums[i]);
//             }
//             if(is_square(nums[i]) && !hs.contains(nums[i])){
//                 hs.add(nums[i]);
//             }    
//         }
//         for (int x : hs) {
//             int current_streak=1;
//             int current=x;
//             while(hs.contains(current*current)){
//                 current=current*current;
//                 current_streak++;
//             }
//             streak=Math.max(streak, current_streak);
            
//         }

//         // int[] new_nums=new int[hs.size()];
//         // int temp_count=0;
//         // for (int x : hs) {
//         //     System.out.print(x+" ");
//         //     new_nums[temp_count++]=x;            
//         // }
//         // System.out.println();
//         // System.out.println("-->new Number(before sorting )");
//         // for(int i=0;i<new_nums.length;i++){
//         //     System.out.print(new_nums[i]+" ");
//         // }
//         // System.out.println();
//         // for(int i=0;i<new_nums.length;i++){
//         //     for (int j=i+1;j<new_nums.length;j++){
//         //         if(new_nums[i]>new_nums[j]){
//         //             int temp=new_nums[i];
//         //             new_nums[i]=new_nums[j];
//         //             new_nums[j]=temp;
//         //         }
//         //     }
//         // }
//         // System.out.println("-->new Number");
//         // for(int i=0;i<new_nums.length;i++){
//         //     System.out.print(new_nums[i]+" ");
//         // }
//         // System.out.println();
//         // int temp_streak=1;
//         // for(int i=1;i<new_nums.length;i++){
//         //     if(new_nums[i]==(new_nums[i-1]*new_nums[i-1])){
//         //         temp_streak++;
//         //     }
//         //     else{
//         //         temp_streak=0;
//         //     }
//         //     if(temp_streak>streak){
//         //         streak=temp_streak;
//         //     }
//         // }
        
//         return (streak!=1)?streak:-1;
//     }
//   boolean is_square(int n){
//         boolean b=false;
//         for (int i = 2; i < n/2+1; i++) {
//             if(i*i==n){
//                 b=true;
//                 break;
//             }          
//         }
//         return b;
//     }
//     public static void main(String[] args) {
//         int[] x={2,3,5,6,7};
//         System.out.println(new Solution_2501().is_square(4));
//         System.out.println(new Solution_2501().longestSquareStreak(x));
//     }
// }
class Solution_2501{
    public int longestSquareStreak(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        Arrays.sort(nums);
        int res = -1;

        for (int num : nums) {
            int sqrt = (int) Math.sqrt(num);

            if (sqrt * sqrt == num && mp.containsKey(sqrt)) {
                mp.put(num, mp.get(sqrt) + 1);
                res = Math.max(res, mp.get(num));
            } else {
                mp.put(num, 1);
            }
        }
        return res;
    }
} 
import java.util.HashMap;

class LT_2570 {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        HashMap<Integer,Integer> hp=new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            int key=nums1[i][0];
            int value=+nums1[i][1];
            // int value=hp.getOrDefault(nums1[i][0], 0)+nums1[i][1];
            hp.put(key,value);
        }
        for(int i=0;i<nums2.length;i++){
            int key=nums2[i][0];
            // int value=+nums1[i][1];
            int value=hp.getOrDefault(nums2[i][0], 0)+nums2[i][1];
            hp.put(key,value);
        }
        int ans[][]=new int[hp.size()][2];
        int k=0;
        for(Integer key:hp.keySet()){
            ans[k][0]=key;
            ans[k][1]=hp.get(key);
        }
        // print(ans);
        for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans.length-i;j++){
                if(ans[j][0]>ans[j+1][0]){
                    int temp=ans[j][0];
                    ans[j][0]=ans[j+1][0];
                    ans[j+1][0]=temp;
                }
            }
        }
        return ans;
    }
    
}
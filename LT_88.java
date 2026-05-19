

class Solution_88{
    public int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int[] ans=new int[m+n];
        if(n!=0 && m!=0){
            int i=0,j=0,k=0;
            while(i<(m+n)){
                int val=0;
                int choice=0;
                if(nums1[j]<nums2[k] && nums1[j]!=0){
                    val=nums1[j];
                    choice=1;
                }else{
                    val=nums2[k];
                    choice=2;
                }
                ans[i]=val;
                System.err.println(i+" "+j+" "+k+" "+val+" ");
                if(choice==1){
                    j++;
                }else{
                    k++;
                }
                
                i++;
            }
            nums1=ans;
        }
        return nums1;
    }
    public static void main(String[] args) {
        int[] num1={1,2,3,0,0,0};
        int[] num2={2,5,6};
        int[] ans=new Solution_88().merge(num1, 3, num2, 3);
        for (int x : ans) {
            System.out.print(x+" ");
            
        }
    }
}
class Solution_2601{
    public boolean primeSubOperation(int[] nums) {
        boolean ans=true;
        for(int i=1;i<nums.length;i++){
            if(!(nums[i]>nums[i-1])){
                int flag=0;
                int last=nums[i];
                while(flag==0){
                    int prime=getPrime(last);
                    // System.out.println(i+" "+prime+" "+last);
                    if(prime==-1){
                        return false;
                    }
                    if(nums[i]>nums[i-1]-prime){

                        flag++; 
                    }
                }
            }
            printArray(nums);
        }
        return ans;
    }
    static void printArray(int num[]){
        for(int x:num){
            System.out.print(x+" ");
        }
        System.out.println();
    }
    static int getPrime(int num){
        // int count=0;
        boolean b=true;
        int temp=num-1;
        while(temp>1){
            for(int i=2;i<temp/2;i++){
                if(temp%i==0){
                    b=false;
                    break;
                }
            }
            if(b){
                return temp;
            }else{
                temp--;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] x={5,8,3};
        System.out.println(new Solution_2601().primeSubOperation(x));
    }
}
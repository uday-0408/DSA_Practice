// package GFG;

 class G_2 {
    void pushZerosToEnd(int[] arr) {
        // code here
        int last=arr.length;
        for(int i=0;i<last;i++){
            if(arr[i]!=0){
                continue;
            }else{
                int idx=i;
                int temp=arr[i];
                while(idx<last-1){
                    temp=arr[idx];
                    arr[idx]=arr[idx+1];
                    arr[idx+1]=temp;
                    idx++;
                }
                last--;
                i--;
            }
        }
        System.out.println("Array after pushing zeros to end:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("Done");
        // return arr;
    }
    public static void main(String[] args) {
        G_2 g = new G_2();
        int[] arr = {3,5,0,0,4};
        g.pushZerosToEnd(arr);
    }
}

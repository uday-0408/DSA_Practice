
class q1 {

    public int maxProduct(int n) {
        // int product = 1;
        int max1 = 0;
        int max2 = 0;
        int count=0;
        while (n > 0) {
            int digit = n % 10;
            if(max1==0){
                max1 = digit;
            }else if(max2==0){
                max2 = digit;
            }else{
                if (max1 < digit) {
                // max2 = max1;
                max1 = digit;
            }else if(max2<digit){
                max2=digit;
            }
            }
            count++;
            n=n/10;
            System.out.println("Max1: "+max1+" Max2: "+max2+" digit: "+digit);

        }
        if(max1==0){
            return 0;
        }
        if(max2==0 && count==1){
            max2=1;
        }
        return max1*max2;
    }
    public static void main(String[] args) {
        q1 obj = new q1();
        System.out.println(obj.maxProduct(724));
    }
}

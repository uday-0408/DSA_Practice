class Solution_8{
    public int myAtoi(String s) {
        if(s.length()==0){
            return 0;
        }else{
             int number=0;
        int flag=0;
        boolean isnagetive=false;
        int index=0;
        int sign=0;
        while(s.charAt(index)==' ' && index<s.length()-1){
         index++;
        }
        int whitespacetill=index;
        while(flag==0 && index<s.length()){
            if(Character.isDigit(s.charAt(index))){
                int digit=Character.valueOf(s.charAt(index))-'0';
                System.out.println("DIGIT : "+digit);
                if(number>(Integer.MAX_VALUE-digit)/10){
                    return isnagetive?Integer.MIN_VALUE:Integer.MAX_VALUE;
                }else{
                    number=number*10+digit;
                }
            }else if(s.charAt(index)=='+' && sign==0 && index==whitespacetill){
                isnagetive=false;
                sign=1;
            }else if(s.charAt(index)=='-' && sign==0 && index==whitespacetill){
                isnagetive=true;
                sign=1;
            }else{
                flag=1;
                break;
            }
            index++;
        }

        System.out.println(number);
        return (isnagetive)?(number*-1):number;
    
        }
    }
     
    public static void main(String[] args) {
        System.out.println(new Solution_8().myAtoi("-91283472332"));
        // String s="10010110";
        // System.out.println(s.substring(0, 0)+"--"+s.substring(2, 8));
    }
}
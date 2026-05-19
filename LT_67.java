class Solution {
    public String addBinary(String a, String b) {
        if(a.length()!=b.length()){
            int length=Math.max(a.length(), b.length());
            if(a.length()>b.length()){
                for(int i=0;i<a.length()-b.length();i++){
                    b="0"+b;
                }
            }else{
                for(int i=0;i<a.length()-b.length();i++){
                    a="0"+a;
                }
            }
        }
        int carry=0;
        int index=a.length();
        while(index>=0){
            
        }

    }
    public static void main(String[] args) {
        
    }
}
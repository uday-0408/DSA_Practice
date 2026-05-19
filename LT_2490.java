class Solution_2490{
    public boolean isCircularSentence(String sentence) {
        String[] arr=sentence.split(" ");
        boolean ans=true;
        for(int i=0;i<arr.length;i++){
            if(i==arr.length-1){
                if(arr[i].charAt(arr[i].length()-1)!=arr[0].charAt(0)){
                    ans=false;
                    System.out.println(i+" "+arr[i].charAt(arr[i].length()-1)+" "+arr[0].charAt(0));
                    break;
                }
            }else{
                if(arr[i].charAt(arr[i].length()-1)!=arr[i+1].charAt(0)){
                    ans=false;
                    System.out.println(i+" "+arr[i].charAt(arr[i].length()-1)+" "+arr[i+1].charAt(0));
                    break;
                }
            }
        }
        return ans;
        
    }
    public static void main(String[] args) {
        System.out.println(new Solution_2490().isCircularSentence("eetcode"));
    }
}
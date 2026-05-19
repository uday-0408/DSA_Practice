class Solution_1768{
    public String mergeAlternately(String word1, String word2) {
        StringBuilder str=new StringBuilder();
        int count=0;
        int index1=0;
        int index2=0;
        while(index1<word1.length() && index2<word2.length()){
            if(count%2==0){
                str=str.append(word1.charAt(index1++));
            }else{
                str=str.append(word2.charAt(index2++));
            }
            count++;
        }
        if(index1<word1.length()){
            str=str.append(word1.substring(index1++));
        }else{
            str=str.append(word2.substring(index2++));
        }
        return str.toString();
    }
}
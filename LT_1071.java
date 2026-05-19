

class Solution_1071{
    public String gcdOfStrings(String str1, String str2) {
        String small = (str1.length()>str2.length())?str2:str1;
        String ans="";
        for(int last=small.length()-1;last>=0;last--){
            int first=0;
            int length=last+1;
            // System.out.println(first+" "+last+" "+str1.length()/length+" "+str2.length()/length);
            if(str1.length()%length==0 && str2.length()%length==0 ){
                int index=0;
                int flag=0;
                while(index<=last){
                    if(str1.charAt(index)==small.charAt(index) && str2.charAt(index)==small.charAt(index)){
                        ans=small.substring(0, last+1);
                        System.out.println(first+" "+last+" "+ans);
                    }
                    index++;
                }
                // return ans;
                // flag=(index==last)?1:0;
                flag=1;
                if(flag==1){
                    String temp=str1.substring(0, length);
                    index=0;
                    System.out.println("temp "+temp);
                    while(index<str1.length()){
                        if(small.charAt(index%(temp.length()))!=str1.charAt(index)){
                            flag=0;
                            break;
                        }
                        System.out.println(temp.charAt(index%(small.length()))+" "+str1.charAt(index));
                        index++;
                    }
                    index=0;
                    while(index<str2.length()){
                        if(small.charAt(index%(temp.length()))!=str2.charAt(index)){
                            flag=0;
                            break;
                        }
                        index++;
                    }
                    if(flag==1){
                        return ans;
                    }
                }
            }
        }
        return "NOthing";
    }
    public static void main(String[] args) {
        System.out.println(new Solution_1071().gcdOfStrings("ABCABC", "ABC"));
    }
}
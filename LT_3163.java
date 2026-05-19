class Solution_3163{
    public String compressedString(String word) {
        StringBuilder ans = new StringBuilder();
        int index=0;
        while(index<word.length()){
            char temp=word.charAt(index);
            int count=1;
            while(index<word.length()-1 && word.charAt(index+count)==temp && count<9){
                count++;
                // System.out.println(word.charAt(index+count)+" count : "+count);

            }
            ans.append(count+""+temp);
            index=index+count;
        }
        return ans.toString();
    }
    public static void main(String[] args) {
        System.out.println(new Solution_3163().compressedString("aaabcaae"));
    }
}
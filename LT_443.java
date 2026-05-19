class Solution {
    public int compress(char[] chars) {
        StringBuilder sb=new StringBuilder();
        int index=0;
        while(index<chars.length){
            char temp=chars[index];
            int count=1;
            while(index<chars.length && chars[index]==temp && count<9){
                count++;
                index++;
            }
            if(count==1){
                sb.append(temp);
            }else{
                sb.append(count+""+temp);
            }
        }
        chars=sb.toString().toCharArray();
        return chars.length;
    }
}
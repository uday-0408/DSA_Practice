class Solution_345{
    public String reverseVowels(String s) {
        int left=0;
        char[] arr=s.toCharArray();
        int right=s.length()-1;
        // StringBuilder sb=new StringBuilder();
        while(left<=right){
            if(isVowel(arr[left])){
                // System.out.println(arr[left]);
                // System.out.println(arr[right]+" "+isVowel(arr[right]));
                while(left<=right && !isVowel(arr[right])){
                    right--;
                    // System.out.println(arr[left]+" "+arr[right]);
                }
                char temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                right--;
            }
            left++;
        } 
        return new String(arr);
    }
    boolean isVowel(char c){
        c=Character.toUpperCase(c);
        return c == 'A' || c == 'E' || c == 'I' ||c=='O'||c=='U';
    }
    public static void main(String[] args) {
        String s="leetcode";
        System.out.println(new Solution_345().reverseVowels(s));

    }
}
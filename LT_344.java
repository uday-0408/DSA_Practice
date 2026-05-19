/*Write a function that reverses a string. The input string is given as an array of characters s.

You must do this by modifying the input array in-place with O(1) extra memory. */
class Solution_344{
    public void reverseString(char[] s) {
        for(int i=0;i<s.length/2;i++){
           // System.out.println("hehe");
            char temp=s[i];
            s[i]=s[s.length-1-i];
            s[s.length-1-i]=temp;
        }
        for (char x : s) {
            System.out.print(x+" ");
            
        }
    }
    public static void main(String[] args) {
        char []x={'h','e','l','l','o'};
        new Solution_344().reverseString(x);
    }
}

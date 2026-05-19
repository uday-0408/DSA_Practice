class Solution_151{
    public String reverseWords(String s) {
        String[] str = s.trim().split("\\s+");//this slits string by one or more spaces
        StringBuilder sb=new StringBuilder();
        for (int i = str.length - 1; i >= 0; i--) {
            sb.append(str[i]); // Append the word
            if (i != 0) {
                sb.append(" "); // Add a space between words
            }
        }
        return sb.toString().trim();
    }
    public static void main(String[] args) {
        System.out.println(new Solution_151().reverseWords("a good   example"));
    }
}
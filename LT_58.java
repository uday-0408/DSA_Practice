class Solution_58{
    public int lengthOfLastWord(String s) {
        s=s.trim();
        String[] temp=s.split(" ");
        return temp[temp.length-1].length();
    }
}
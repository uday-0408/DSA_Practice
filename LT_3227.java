
public class LT_3227 {

    public boolean doesAliceWin(String s) {
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return true;
            }

        }
        return false;
    }

    public static void main(String[] args) {
        LT_3227 lt = new LT_3227();
        String s = "leetcode";
        System.out.println(lt.doesAliceWin(s));
    }
}

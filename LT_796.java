
class LT_796 {

    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }
        int s_index = 0;
        int g_index = 0;
        while (goal.charAt(g_index) != s.charAt(s_index)) {
            s_index++;
        }
        while (g_index < goal.length()) {
            if (s.charAt(s_index) != goal.charAt(g_index++)) {
                return false;
            } else {
                s_index = (s_index + 1) % s.length();
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(new LT_796().rotateString("absdae", "deabs"));
        // System.out.println((5/2));
    }
}

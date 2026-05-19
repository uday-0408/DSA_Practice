
import java.util.Arrays;

public class LT_6 {

    public String convert(String s, int numRows) {
        String[] res = new String[numRows];
        if (res.length == 1) {
            return s;
        }
        Arrays.fill(res, "");
        int pos = 0;
        boolean way = true;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (count == numRows - 1) {
                if (way) {
                    way = false;
                } else {
                    way = true;
                }
                count = 0;
            }
            System.err.println("pos " + pos + " " + s.charAt(i) + " " + way);
            res[pos] += s.charAt(i);
            if (way) {
                pos++;
                count++;
            } else {
                pos--;
                count++;
            }

        }
        StringBuilder ans = new StringBuilder();
        for (String x : res) {
            System.out.print(x + " ");
            if (x != null) {
                ans.append(x);
            }

        }
        System.out.println();
        return ans.toString();
    }

    public static void main(String[] args) {
        LT_6 lt = new LT_6();
        String s = "AB";
        int numRows = 1;
        System.out.println(lt.convert(s, numRows));
    }

}

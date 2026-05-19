
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class LT_763 {

    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            int start = i;
            int end = s.lastIndexOf(s.charAt(i));
            for (int j = start; j < end; j++) {
                int lastIndexOfNextChar = s.lastIndexOf(s.charAt(j));
                if (lastIndexOfNextChar > end) {
                    end = lastIndexOfNextChar;
                }
            }
            result.add(end - start + 1);
            i = end;
        }
        return result;

    }

    public static void main(String[] args) {
        LT_763 lt = new LT_763();
        System.out.println(lt.partitionLabels("ababcbacadefegdehijhklij"));
    }

}

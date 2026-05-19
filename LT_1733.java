import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LT_1733 {

    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        // Step 1: Build map person → set of languages
        Map<Integer, Set<Integer>> langMap = new HashMap<>();
        for (int i = 0; i < languages.length; i++) {
            langMap.put(i + 1, new HashSet<>());
            for (int lang : languages[i]) {
                langMap.get(i + 1).add(lang);
            }
        }

        // Step 2: Find friendships where they cannot communicate
        Set<Integer> needTeach = new HashSet<>();
        for (int[] f : friendships) {
            int a = f[0], b = f[1];
            Set<Integer> langsA = langMap.get(a);
            Set<Integer> langsB = langMap.get(b);

            // check if they share a language
            boolean canTalk = false;
            for (int lang : langsA) {
                if (langsB.contains(lang)) {
                    canTalk = true;
                    break;
                }
            }

            // if they cannot talk → mark them for possible teaching
            if (!canTalk) {
                needTeach.add(a);
                needTeach.add(b);
            }
        }

        // Step 3: For all languages, see which one requires the fewest teachings
        int minTeach = Integer.MAX_VALUE;
        for (int lang = 1; lang <= n; lang++) {
            int count = 0;
            for (int person : needTeach) {
                if (!langMap.get(person).contains(lang)) {
                    count++;
                }
            }
            minTeach = Math.min(minTeach, count);
        }

        return (minTeach == Integer.MAX_VALUE) ? 0 : minTeach;
    }
    public static void main(String[] args) {
        LT_1733 lt = new LT_1733();
        int[][] languages = {{1,2,3},{3,4},{2,5}};
        int[][] friendships = {{1,2},{1,3},{2,3}};
        System.out.println(lt.minimumTeachings(5, languages, friendships));
    }
}

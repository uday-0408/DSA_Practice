
import java.util.ArrayList;
import java.util.List;

public class LT_139 {

    public boolean wordBreak(String s, List<String> wordDict) {
        List<String> temp = new ArrayList<>();
        String s1 = s;
        for (String word : wordDict) {
            if (s1.contains(word)) {
                temp.add(word);
                s = s.replace(word, "");
            }
        }
        for (String x : temp) {
            System.out.print(x + " ");
        }
        System.out.println();
        String demo = s1;
        if (!s.isEmpty()) {
            for (String x : temp) {
                demo = demo.replace(x, "");
                System.out.print(demo + " " + x);
                if (temp.contains(demo)) {
                    return true;
                } else {
                    demo = s1;
                }
                System.out.println();
            }
        }
        return s.isEmpty() || demo.isEmpty();
    }

    public boolean wordBreak2(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length() + 1];
        int maxlength = wordDict.stream().mapToInt(String::length).max().orElse(0);
        dp[0] = true;
        System.out.println("Dict size : " + wordDict.size());
        System.out.println("Max Length : " + maxlength);
        for (int i = 1; i < dp.length; i++) {
            // System.out.println(i - maxlength + " ");
            for (int j = i; (j >= i - maxlength && j >= 0); j--) {
                String temp = s.substring(j, i);
                boolean pre = (j > 0) ? dp[j] : true;
                System.out.println("Max J: " + (i - maxlength) + " i: " + i + " j: " + j + " temp: " + temp + " pre: " + pre + " " + (j - maxlength));
                // System.out.println("temp : " + temp);
                if (wordDict.contains(temp) && pre) {
                    dp[i] = true;
                }
            }
        }
        printArray(dp);
        return dp[s.length()];
    }

    void printArray(boolean[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(i + ":" + arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LT_139 lt = new LT_139();
        List<String> wordDict = new ArrayList<>();
        wordDict.add("leet");
        wordDict.add("code");
        // System.out.println(lt.wordBreak2("leetcode", wordDict)); // Expected: true
        List<String> wordDict1 = new ArrayList<>();
        wordDict1.add("apple");
        wordDict1.add("pen");
        // System.out.println(lt.wordBreak2("applepenapple", wordDict1)); // Expected: true
        List<String> wordDict2 = new ArrayList<>();
        wordDict2.add("cats");
        wordDict2.add("dog");
        wordDict2.add("sand");
        wordDict2.add("and");
        wordDict2.add("cat");
        // System.out.println(lt.wordBreak2("catsandog", wordDict2)); // Expected: false
        List<String> wordDict3 = new ArrayList<>();
        wordDict3.add("car");
        wordDict3.add("ca");
        wordDict3.add("rs");
        System.out.println(lt.wordBreak2("cars", wordDict3)); // Expected: true
    }
}

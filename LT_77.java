
import java.util.ArrayList;
import java.util.List;

public class LT_77 {

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (k == 0) {
            return result;
        }
        List<Integer> list = new ArrayList<>();
        backtrack(result, list, n, k, 1);
        return result;

    }

    void backtrack(List<List<Integer>> result, List<Integer> list, int n, int k, int start) {
        if (list.size() == k) {
            result.add(new ArrayList<>(list));
            return;
        }
        for (int i = start; i <= n; i++) {
            list.add(i);
            backtrack(result, list, n, k, i + 1);
            list.remove(list.size() - 1);
        }

    }
    // public List<List<Integer>> combine(int n, int k) {
    //     List<List<Integer>> result = new ArrayList<>();
    //     if (k == 0) {
    //         return result;
    //     }
    //     int[] freq = new int[n];
    //     Arrays.fill(freq, 0);
    //     for (int i = 1; i <= n; i++) {
    //         List<Integer> list = new ArrayList<>();

    //         if (freq[i - 1] < k) {
    //             list.add(i);
    //             freq[i - 1]++;
    //         }
    //         for (int j = i + 1; j <= n; j++) {
    //             System.out.println("i: " + i + " freq-i: " + freq[i - 1] + " j: " + j + " freq-j: " + freq[j - 1]);
    //             printList(list);
    //             if (freq[j - 1] < k && !list.contains(j)) {
    //                 list.add(j);
    //                 freq[j - 1]++;
    //             }
    //         }
    //         if (list.size() == k) {
    //             result.add(list);
    //         }
    //     }
    //     for (List<Integer> l : result) {
    //         for (Integer i : l) {
    //             System.out.print(i + " ");
    //         }
    //         System.out.println();
    //     }
    //     return result;
    // }
    // void printList(List<Integer> list) {
    //     for (Integer i : list) {
    //         System.out.print(i + " ");
    //     }
    //     System.out.println();
    // }
    public static void main(String[] args) {
        LT_77 lt_77 = new LT_77();
        lt_77.combine(4, 2);
    }

}


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LT_950 {

    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int n = deck.length;
        int temp[]=new int[n];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            queue.add(i);
        }
        for (int i = 0; i < n; i++) {
            int index = queue.pollFirst();
            temp[index] = deck[i];
            if (!queue.isEmpty()) {
                queue.add(queue.pollFirst());
            }
        }

        
        return temp;
    }

    public static void main(String[] args) {
        LT_950 solution = new LT_950();
        int[] deck = {17, 13, 11, 2, 3, 5, 7};
        int[] result = solution.deckRevealedIncreasing(deck);
        System.out.println("Final result: " + Arrays.toString(result));
    }
}

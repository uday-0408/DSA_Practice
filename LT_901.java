
import java.util.Stack;

public class LT_901 {
    Stack<Integer[]> stack;
    public LT_901() {
        stack = new Stack<>();
    }

    public int next(int price) {
        int count = 1;
        while(!stack.isEmpty() && stack.peek()[0]<=price){
            count+=stack.pop()[1];
        }
        int res=count;
        stack.push(new Integer[]{price, count});
        return res;
    }
}

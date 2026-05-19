import java.util.Stack;

public class LT_1475 {
    public int[] finalPrices(int[] prices) {
        // int[] res=new int[prices.length];
        Stack<Integer> st = new Stack<>();
        for(int i=prices.length-1;i>=0;i--){
            while(!st.isEmpty() && prices[st.peek()]>=prices[i]){
                int poppedIndex = st.pop();
                System.out.println("Processing: " + prices[i] + " Popped Index: " + poppedIndex + " Stack: " + st);
                prices[poppedIndex] -= prices[i];
            }
            st.push(i);
        }
        System.out.println("Final Prices from method ");
        // for(int i=0;i<prices.length;i++){
        //     res[i]=prices[i];
        // }
        return prices;
    }
    public static void main(String[] args) {
        LT_1475 lt = new LT_1475();
        int[] prices = {8, 4, 6, 2, 3};
        int[] result = lt.finalPrices(prices);
        System.out.print("Final Prices: ");
        for(int price : result) {
            System.out.print(price + " ");
        }
        System.out.println("HII");
    }

}

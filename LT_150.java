
import java.util.Stack;

public class LT_150 {

    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        int ans = 0;
        for (int i = 0; i < tokens.length; i++) {
            String str = tokens[i];
            if (str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")) {
                int num2 = st.pop();
                int num1 = st.pop();
                double temp=0;
                if (str.equals("+")) {
                    temp = num1 + num2;
                } else if (str.equals("-")) {
                    temp = num1 - num2;
                }else if(str.equals("*")){
                    temp=num1*num2;
                }else if(str.equals("/")){
                    temp=num1/num2;
                }else if(str.equals("^")){
                    temp = Math.pow(num1, num2);
                }
                st.push((int)temp);

            }else{
                st.push(Integer.parseInt(str));
            }
            System.out.println("Stack: "+st);
        }
        if(st.size()==1)return st.pop();
        
        for(int x:st){
            ans=ans*10+x;
        }
        return ans;
    }
    public static void main(String[] args) {
        LT_150 lt = new LT_150();
        String[] tokens = {"2","1","+","3","*"};
        System.out.println(lt.evalRPN(tokens));
    }
}

import java.util.Stack;

public class LT_1047 {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        for(char x:s.toCharArray()){
            if(st.isEmpty()){
                st.push(x);
            }else{
                if(st.peek()==x){
                    st.pop();
                }else{
                    st.push(x);
                }
            }

            
            System.out.println(st);
        }
        StringBuilder str=new StringBuilder();
        for(char x:st){
            str=str.append(x);
        }
        return str.toString();
    }
    public static void main(String[] args) {
        LT_1047 lt=new LT_1047();
        String s="azxxzy";
        System.out.println(lt.removeDuplicates(s));
    }
}

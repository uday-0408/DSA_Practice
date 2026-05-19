
import java.util.Stack;

public class LT_227 {
    public int calculate(String s) {
        Stack<Integer> st=new Stack<>();
        int ans=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int digit=0;
            if(Character.isDigit(c)){
                while(i<s.length() && Character.isDigit(s.charAt(i))){
                    c=s.charAt(i++);
                    digit=digit*10+(c-'0');
                }
                st.push(digit);
                i--;
                System.out.println("Character: "+c+" Digit: "+digit+" Stack :"+st);
            }else{
                // System.out.println(c);
                if(c=='_')continue;
                int b=st.pop();
                int a=st.pop();
                double temp=0.0;
               
                switch (c) {
                    case '+':temp=a+b;
                    break;
                    case '-':temp=a-b;
                    break;
                    case '*':temp=a*b;
                    break;
                    case '/':temp=a/b;
                    break;
                    case '^':temp=Math.pow(a, b);
                    break;  
                    default:
                        throw new AssertionError();
                }
                st.push((int)temp);
                System.out.println("Character: "+c+" Stack :"+st+" temp: "+temp);
            }
        }
        if(st.size()==1)return st.pop();
        
        for(int x:st){
            ans=ans*10+x;
        }
        return ans;
    }
    public int OperatorValue(char c){
        switch (c) {
            case '+':return 1;
            case '-':return 1;
            case '*':return 2;
            case '/':return 2;
            case '^':return 3;        
            default:
                throw new AssertionError();
        }
    }
    public String toPostfix(String s){
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                while(i<s.length() && Character.isDigit(s.charAt(i))){
                    sb.append(s.charAt(i++));
                }
                sb.append("_");
                i--;
            }else if(c=='('){
                st.push(c);
            }else if(c==')'){
                while(!st.isEmpty() && st.peek()!='('){
                    sb.append(st.pop());
                }
                st.pop();
            }
            else if(c=='+' ||c=='-' ||c=='*' ||c=='/'||c=='^'){
                while(!st.isEmpty() && OperatorValue(st.peek())>=OperatorValue(c)){
                    if(c=='^' && st.peek()=='^')break;
                    sb.append(st.pop());
                }
                st.push(c);
            }
        }
        while(!st.isEmpty()){
            sb.append(st.pop()+"_");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        LT_227 lt=new LT_227();
        String equation=" 3+2*2";
        System.out.println("Answer : "+lt.toPostfix(equation));
        String c[]=lt.toPostfix(equation).split("_");
        // System.out.println(c.length);
        // for(String s:c){
        //     System.out.print(s+" ");
        // }
        System.out.println("Calcuation ans");
        System.out.println(lt.calculate(lt.toPostfix(equation)));
        
    }
}

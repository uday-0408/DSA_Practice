
import java.util.Arrays;
import java.util.Stack;

public class LT_739 {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
        int[] res=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            System.out.println("i :"+i+" temprature: "+temperatures[i]);
            st.push(temperatures[i]);
        }
        int idx=temperatures.length-1;
        Stack<Integer> temp = (Stack<Integer>) st.clone();
        // Stack<Integer> temp=st;
        System.out.println("Stack at the start: "+st+" temp Stack: "+temp);
        for(int i=0;i<temperatures.length;i++){
            res[i]=0;
            while(!st.isEmpty()  && idx>i){
                if(temperatures[i]<st.peek()){
                    res[i]=idx-i;
                    st.pop();
                }else{
                    st.pop();
                }
                System.out.println("temprature: "+temperatures[i]+" stack: "+st+" index: "+idx+" responce: "+res[i]+" i: "+i);
                idx--;
            }
            st=(Stack<Integer>) temp.clone();;
            idx=temperatures.length-1;
            System.out.println("Stack after while loop: "+st);
        }
        return res;
        
    }
    public int[] dailyTemperatures2(int[] temperatures){
        int[] stack=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            stack[i]=temperatures[i];
        }
        int[] res=new int[temperatures.length];
        int pos=stack.length-1;
        int last=0;
        for(int i=0;i<temperatures.length;i++){
            last=i;
            while(pos>last){
                if(temperatures[i]<stack[pos]){
                    res[i]=pos-i;
                    pos--;
                }else{
                    pos--;
                }
            }
            pos=temperatures.length-1;
        }
        return res;
    }
    // AI
    public int[] dailyTemperatures3(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>(); // stores indices

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && temperatures[i] > temperatures[st.peek()]) {
                int prevIndex = st.pop();
                res[prevIndex] = i - prevIndex;
            }
            st.push(i);
        }

        return res;
    }
    public static void main(String[] args) {
       LT_739 lt=new LT_739();
       int[] temperatures={35,32,86,74,78,48,57,70,70,67,44,93,47,49,44,44,76,56,54,77,80,72,51,77,79,30,31,70,82,37,76,33,81,99,50,56,97,72,84,74,75,58,37,80,73,32,70,49,30,89,97,84,93,76,74,53,55,66,31,49,60,37,55,31,79,37,45,40,32,70,76};
       int[] res1=lt.dailyTemperatures(temperatures);
       int[] res2=lt.dailyTemperatures2(temperatures);
       System.out.println(Arrays.toString(res1));
       System.out.println(Arrays.toString(res2));
    }


    public int getNextWarmDay(int temprature,int[] sorted){
        int high=sorted.length-1;
        int low=0;
        int mid=(high+low)/2;
        while(low<high){
            if(sorted[mid]>temprature){
                high=mid;
            }else if(sorted[mid]<temprature){
                low=mid+1;
            }else if(sorted[mid]==temprature){
                return (mid<sorted.length-1)?sorted[mid+1]:-1;
            }
        }
        return -2;
    }
}

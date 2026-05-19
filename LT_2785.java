// import java.util.*;

import java.util.ArrayList;
import java.util.List;

public class LT_2785{
    public String sortVowels(String s) {
        List<Character> list=new ArrayList<Character>();
        for(char c:s.toCharArray()){
            if(isVowel(c)){
                list.add(c);
            }
        }
        list.sort((a,b)->{
            if((int)a>(int)b) return 1;
            else if((int)a==(int)b) return 0;
            else return -1;
        });
        StringBuilder sb=new StringBuilder();
        int j=0;
        for(char c:s.toCharArray()){
            if(isVowel(c)){
                sb.append(list.get(j++));
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
    // @SuppressWarnings("unused")
    public boolean isVowel(char c){
        return "aeiouAEIOU".indexOf(c)!=-1;
    }
    public static void main(String[] args) {
        LT_2785 lt = new LT_2785();
        String s = "lEetcOde";
        System.out.println(lt.sortVowels(s));
    }
}
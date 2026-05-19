import java.util.Hashtable;

public class LT_3403 {
    public String answerString(String word, int numFriends) {
        if (numFriends <= 0 || word == null || word.isEmpty()) {
            return "";
        }else if(numFriends==1){
            return word;
        }
        Hashtable<Character, Integer> charCount = new Hashtable<>();
        StringBuilder result = new StringBuilder();
        int ans_lenght=word.length()-numFriends+1;
        char largest=0;
        for(int x:word.toCharArray()){
            charCount.put((char)x, charCount.getOrDefault((char)x, 0) + 1);
            largest = (char) Math.max(largest, x);
        }
        int[] largest_indexs=new int[charCount.get(largest)];
        int idx=0;
        int temp_count=0;
        while(temp_count<largest_indexs.length){
            if(word.charAt(idx)==largest){
                largest_indexs[temp_count++]=idx;
            }
            idx++;
        }
        System.out.println("HashTable: "+charCount);
        System.out.println("largest: " + largest);
        System.out.println("largest_indexs: "+java.util.Arrays.toString(largest_indexs));
        for(int i=0;i<largest_indexs.length;i++){
            StringBuilder temp = new StringBuilder();
            // if(largest_indexs[i]+numFriends-1>ans_lenght){
            //     // continue;
            //     System.out.println("Nothing");
            // }else{
                while(temp.length()<ans_lenght && temp.length()<word.length()){
                    if(largest_indexs[i]+temp.length()>=word.length()){
                        break;
                    }
                    temp.append(word.charAt(largest_indexs[i]+temp.length()));
                }
                System.out.println("temp: " + temp);
                 result=answerString2(temp, result);
                
                System.out.println("result2: " + answerString2(temp, result));
            // }
        }
        return result.toString();
    }
    public StringBuilder answerString2(StringBuilder temp,StringBuilder result2) {
        int idx1 = 0, idx2 = 0;
        // StringBuilder result = new StringBuilder();
        while(idx1<temp.length() && idx2<result2.length()){
            if(temp.charAt(idx1)==result2.charAt(idx2)){
                idx1++;
                // result.append(temp.charAt(idx1));
                idx2++;
            }else{
                if(temp.charAt(idx1) < result2.charAt(idx2)){
                    // result.append(result2.charAt(idx2));
                   return result2;
            }else{
                //    result.append(temp.charAt(idx1));
                   return temp;
                }
            }
        }
        return (temp.length()>result2.length()) ? temp : result2;
        // return (result2.length()>temp.length()) ? result2 : temp;
    }
    public static void main(String[] args) {
        LT_3403 solution = new LT_3403();
        String word = "xzyz";
        int numFriends = 3;
        // System.out.println("A-B":('b'-'a'));
        String result = solution.answerString(word, numFriends);
        System.out.println("Result: " + result); // Expected output based on the problem statement
    }
}

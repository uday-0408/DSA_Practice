public class LT_394 {
    public String decodeString(String s) {
        System.out.println("decodeString called with: " + s);
        return decode(s);
    }

    public String decode(String s){
        System.out.println("decode called with: " + s);
        if(s.length()==0){
            System.out.println("Empty string, returning...");
            return "";
        }

        StringBuilder result = new StringBuilder();
        int idx = 0;

        while(idx < s.length()){
            char c = s.charAt(idx);

            // If it's a letter, directly add
            if(Character.isLetter(c)){
                result.append(c);
                idx++;
                continue;
            }

            // Otherwise it must be a digit (repeat count)
            int num = 0;
            while(idx < s.length() && Character.isDigit(s.charAt(idx))){
                num = num * 10 + (s.charAt(idx) - '0');
                idx++;
            }

            // Skip '['
            idx++;
            System.out.println("Starting substring decode from index: " + idx);

            // Find the full substring inside [] using decode1
            String remaining = s.substring(idx);
            String temp = decode1(remaining);

            // Fix: handle multi-digit bracket index
            int p = temp.length() - 1;
            while(p >= 0 && Character.isDigit(temp.charAt(p))){
                p--;
            }
            String sub = temp.substring(0, p + 1);
            int lastBracketIndex = Integer.parseInt(temp.substring(p + 1));

            System.out.println("Found substring: " + sub);
            System.out.println("Repeating " + num + " times");

            // Recursively decode the substring
            String decodedInner = decode(sub);
            for(int i=0;i<num;i++){
                result.append(decodedInner);
            }

            idx += lastBracketIndex + 1; // move index after ']'
        }

        return result.toString();
    }

    // Correct bracket matching logic
    public String decode1(String s){
        int count = 1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '[') count++;
            if(s.charAt(i) == ']') count--;
            if(count == 0){
                return s.substring(0, i) + i;
            }
        }
        return "";
    }

    public static void main(String[] args) {
        LT_394 lt = new LT_394();
        String s = "3[z]2[2[y]pq4[2[jk]e1[f]]]ef";
        String res = lt.decodeString(s);
        System.out.println("\nFinal Output: " + res);
    }
}

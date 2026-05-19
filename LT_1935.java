

public class LT_1935 {
    public int canBeTypedWords(String text, String brokenLetters) {
        String[] words = text.split(" ");
        
        int count=0;
        for(String word : words){
            count++;
            for(char c:brokenLetters.toCharArray()){
                String temp=String.valueOf(c);
                if(word.contains(temp)){
                    count--;
                    break;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        LT_1935 lt=new LT_1935();
        String text="hello world";
        String brokenLetters="ad";
        System.out.println(lt.canBeTypedWords(text, brokenLetters));
    }
}

public class LT_38 {
    public String countAndSay(int n) {
        if (n == 1) return "1";
        else{
            return count("1", n, 2);
        }
        
    }
    public String count(String str,int n,int curr){
        if(curr>n){
            return str;
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char current=str.charAt(i);
            int count=0;
            while(i<str.length() && str.charAt(i)==current){
                count++;
                i++;
            }
            i--;
            res.append(count+""+current);
            System.out.println("Count : "+count+" for "+current+" where i is "+i+" and str is "+str+" res:"+res);
        }
        System.out.println("For "+curr+" iteration: "+res.toString());
        return count(res.toString(), n, curr+1);
    }
    public static void main(String[] args) {
        LT_38 lt38 = new LT_38();
        System.out.println("Hello");
        System.out.println(lt38.countAndSay(7)); // 1
    }
}

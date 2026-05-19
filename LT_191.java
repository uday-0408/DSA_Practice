
public class LT_191 {

    public int hammingWeight(int n) {
        String num = Integer.toBinaryString(n);
        int count = 0;
        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) == '1') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LT_191 l = new LT_191();
        System.out.println(l.hammingWeight(9));
    }
}

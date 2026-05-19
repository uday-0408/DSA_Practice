public class LT_838 {
    public String pushDominoes(String dominoes) {
        char[] arr = dominoes.toCharArray();
        int n = arr.length;
        int i = 0;

        int left = -1;  // last seen 'L'
        int right = -1; // last seen 'R'

        while (i < n) {
            if (arr[i] == 'L') {
                if (right == -1) {
                    // fill with L from last L (or start) to current
                    for (int k = left + 1; k < i; k++) {
                        arr[k] = 'L';
                    }
                } else {    
                    // balance between R....L
                    int l = right + 1;
                    int r = i - 1;
                    while (l < r) {
                        arr[l++] = 'R';
                        arr[r--] = 'L';
                    }
                    right = -1; // reset
                }
                left = i;
            } else if (arr[i] == 'R') {
                if (right != -1) {
                    // fill previous dots with R
                    for (int k = right + 1; k < i; k++) {
                        arr[k] = 'R';
                    }
                }
                right = i;
            }
            i++;
        }

        // if trailing R's with no L
        if (right != -1) {
            for (int k = right + 1; k < n; k++) {
                arr[k] = 'R';
            }
        }

        return new String(arr);
    }
    public static void main(String[] args) {
        LT_838 lt=new LT_838();
        String str=".R....RLRR......RL...L..L....R.L.......L..R.....L........RL.L..LR......L...L..RL.R...LRL.....R......";
        System.out.println(lt.pushDominoes(str));
    }
}

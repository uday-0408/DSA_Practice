
public class LT_2401 {

    public int longestNiceSubarray(int[] nums) {
        int n = nums.length;
        int maxLength = 1;
        int left = 0, right = 0;
        int current = 0;
        while (right < n) {
            if ((nums[right] ^ current) == (current + nums[right])) {
                current += nums[right];
                right++;
            } else {
                while ((nums[right] ^ current) != (current + nums[right]) && left <= right) {
                    current -= nums[left];
                    left++;
                }
            }
            maxLength = Math.max(maxLength, right - left);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        LT_2401 lt = new LT_2401();
        // int[] nums = {84139415, 693324769, 614626365, 497710833, 615598711, 264, 65552, 50331652, 1, 1048576, 16384, 544, 270532608, 151813349, 221976871, 678178917, 845710321, 751376227, 331656525, 739558112, 267703680};
        int[] nums = {744437702, 379056602, 145555074, 392756761, 560864007, 934981918, 113312475, 1090, 16384, 33, 217313281, 117883195, 978927664};
        System.out.println(lt.longestNiceSubarray(nums));
    }
}

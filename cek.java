public class cek {
    public static void main(String[] args) {
        int[] nums = { 999, 19, 199 };
        System.out.println(minElement(nums));
    }

    public static int minElement(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int data = 0;
            for (int j = nums[i]; j != 0;) {
                data = data + j % 10;
                j = j / 10;
            }
            result[i] = data;
        }
        for (int i : result) {
            System.out.println(i);
        }
        return 0;
    }
}

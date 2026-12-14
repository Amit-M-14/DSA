public class majoritysum {
    public static int kadaneTheorem(int[] nums) {
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int num : nums) {
            sum += num;

            if (sum > max) {
                max = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = { 2, -2, -1, 1, 1, -2, 2, 3, 12, -3, -2 };
        int ans = kadaneTheorem(nums);
        System.out.println("Max Subarray sum: " + ans);
    }
}
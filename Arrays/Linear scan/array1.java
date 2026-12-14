public class array1 {
    public static int majorityElement(int[] nums) { // Added 'static'
        int n = nums.length;
        int count = 0;
        int el = 0; 

        for (int num : nums) {
            if (count == 0) {
                count = 1;
                el = num;
            } else if (num == el) {
                count++;
            } else {
                count--;
            }
        }

        int actualCount = 0;
        for (int num : nums) {
            if (num == el) {
                actualCount++;
            }
        }

        if (actualCount > n / 2) {
            return el;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2};
        // int[] arr2 = {3, 2, 3};
        // int[] arr3 = {1, 2, 3, 4};

        int ans = majorityElement(nums);
        System.out.println("Majority Element: " + ans); 
    }
}
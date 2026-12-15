public class array1 {
    public int majorityElement(int[] nums) {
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
}

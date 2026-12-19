import java.util.*;
public class threesum {
    public static List<List<Integer>> findTheUniqueTriplets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i = 0; i < n-2; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            int j = i+1;
            int k = n-1;
            while(j<k){
                int sum = nums[i]+nums[j]+nums[k];
                if(sum ==0){
                    ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    while(j<k && nums[j] == nums[j+1]) j++;
                    while(j<k && nums[k]==nums[k-1]) k--;
                    j++;
                    k--;
                }
                else if(sum<0){
                    j++;
                }
                else{
                    k--;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums1 = {-1, 0, 1, 2, -1, -4};
        int[] nums2 = {0, 1, 1};
        int[] nums3 = {0, 0, 0};

        System.out.println("Output 1: " + findTheUniqueTriplets(nums1)); // [[-1, -1, 2], [-1, 0, 1]]
        System.out.println("Output 2: " + findTheUniqueTriplets(nums2)); // []
        System.out.println("Output 3: " + findTheUniqueTriplets(nums3)); // [[0, 0, 0]]
    }
}

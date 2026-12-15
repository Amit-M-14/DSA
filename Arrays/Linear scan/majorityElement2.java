import java.util.*;

public class majorityElement2{
    public static List<Integer> majorityElement(int[] nums){
// the better solution 
        // int n = nums.length;
        // int minFrequency = (n/3)+1;

        // List<Integer> ans = new ArrayList<>();
        // HashMap<Integer, Integer> map = new HashMap<>();

        // for (int num : nums){
        //     int currCount = map.getOrDefault(num, 0)+1;
        //     map.put(num, currCount);

        //     if (currCount == minFrequency){
        //         ans.add(num);
        //     }

        //     if(ans.size() == 2){
        //         break;
        //     }
        // }
        // return ans;

        // Optimal solution
        int n = nums.length;
        int count1 = 0;
        int count2 = 0; 
        int el1 = Integer.MIN_VALUE;
        int el2 = Integer.MIN_VALUE;

        for(int num : nums){
            if(count1 == 0 && num != el2){
                count1 = 1;
                el1 = num;
            }
            else if(count2 == 0 && num != el1){
                count2 = 1;
                el2 = num;
            }
            else if(num == el1){
                count1++;
            }
            else if(num == el2){
                count2++;
            }
            else{
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for(int num : nums){
            if(num == el1){
                count1++;
            }
            else if(num == el2){
                count2++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        int threshold = n/3;
        if(count1 > threshold){
            ans.add(el1);
        }
        if(count2 > threshold){
            ans.add(el2);
        }
        return ans;
    }
}
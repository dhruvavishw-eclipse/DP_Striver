import java.util.*;
public class _17_LC_560_Subarray_Sum_Equals_K {
    public static void main(String[] args) {
        // Input: nums = [1,1,1], k = 2
        int [] nums = {1,1,1};
        int k=2;

        System.out.println(subarraySum(nums, k));  // Output=2;
    }

        public static int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for(int ele : nums) {

            sum += ele;

            if(map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

}

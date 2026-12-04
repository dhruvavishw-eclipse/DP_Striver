import java.util.*;
public class _41_LC_300_Longest_Increasing_Subsequence {
    public static void main(String[] args) {
        int[] nums = new int[]{10, 9, 2, 5, 3, 7, 101, 18};

        System.out.println(lengthOfLIS(nums));  // 4
        System.out.println(LIS(nums));
    }
   
    public static int lengthOfLIS(int[] nums) {
        // This from LC 
        int n=nums.length;
        int dp[]=new int [n];
        int max=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<=i-1;j++){
               if(nums[j]<nums[i]){
                dp[i]=Math.max(dp[i],dp[j]);
               }
            }
               dp[i]+=1;
               max=Math.max(dp[i],max);
        }
        return max;
    }
  


     public static int LIS(int[] nums) {
        // This is from TUF
        int n = nums.length;
        int[] temp = new int[n];
        int len = 0;

        for(int i = 0; i < n; i++) {
            int low = 0;
            int high = len;
            // Find first element >= nums[i]
            while(low < high) {
                int mid = low + (high - low) / 2;
                if(temp[mid] >= nums[i]) {
                    high = mid;
                }
                else {
                    low = mid + 1;
                }
            }
            temp[low] = nums[i];
            if(low == len) {
                len++;
            }
        }
        return len;
    }


}



import java.util.Arrays;

public class _05_LC_198_House_Robber {
    public static void main(String[] args) {
        // Input: nums = [2,7,9,3,1]
        int [] nums = {2,7,9,3,1};

        System.out.println(rob(nums));  //Output: 12
    }
   
    static int dp[];

     public static int loot(int idx,int[] nums){
        if(idx>=nums.length) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int pick= nums[idx]+ loot(idx+2,nums);
        int skip=loot(idx+1,nums);
        return dp[idx]=Math.max(pick,skip);
     }

    public static int rob(int[] nums) {
        int n=nums.length;
        dp=new int [n];
        Arrays.fill(dp,-1);
        return loot(0,nums);
    }


}

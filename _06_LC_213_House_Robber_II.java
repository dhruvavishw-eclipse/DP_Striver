import java.util.*;
public class _06_LC_213_House_Robber_II {
    public static void main(String[] args) {
        int [] nums = {1,2,3,1};

        System.out.println(rob(nums)); // Output =4;
    }
 
      static int dp[];
    
    public static int house(int nums[],int idx,int n){
         
          if(idx>=n) return 0;
          if(dp[idx]!=-1) return dp[idx];
          int pick= nums[idx]+ house(nums,idx+2,n);
          int skip=house(nums,idx+1,n);
          return dp[idx]=Math.max(pick,skip);
    }

    public static int rob(int[] nums) {
        int n=nums.length;
        dp=new int [n];
         if(n==1 ) return nums[0];
        Arrays.fill(dp,-1); 
        int ans1=house(nums,0,n-1);
         Arrays.fill(dp,-1); 
         int ans2=house(nums,1,n);
        return Math.max(ans1,ans2);
    
    }


}

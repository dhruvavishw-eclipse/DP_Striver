import java.util.*;
public class _15_LC_Partition_Equal_Subset_Sum {
    public static void main(String[] args) {
        // Input: nums = [1,5,11,5]
        int [] nums = {1,5,11,5};

        System.out.println(canPartition(nums));  // True;
    }

     public static boolean subset(int i,int target,int []nums,int dp[][]){
        if(i==nums.length){
            if (target==0) return true;
            else return false;
        }
        if(dp[i][target]!=-1) return (dp[i][target]==1);
        boolean skip = subset(i+1,target,nums,dp);

     boolean pick = false;

     if(nums[i] <= target) {
    pick = subset(i+1,target-nums[i],nums,dp);
       }

       boolean ans = pick || skip;
        dp[i][target]=(ans) ? 1:0;
        return ans;

        
    }


    public static boolean canPartition(int[] nums) {
        int sum=0;
        for(int ele: nums){
           sum+=ele;
        }
        if(sum %2 !=0) return false;
        int target=sum/2;
        int n=nums.length;
        int dp[][]=new int [n][target+1];
         for(int i=0;i<n;i++){
            for(int j=0;j<=target;j++){
                dp[i][j]=-1;
            }
         }
        return subset(0,target,nums,dp);
    }
}



import java.util.*;
public class _51_LC_312_Burst_Balloons {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 1, 5, 8};

        System.out.println(maxCoins(nums));  // 167
    }
  
    
    public static int maxCoins(int[] nums) {
        int n=nums.length;       
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        int dp [][]=new int [n+2][n+2];
        for(int i=0;i<n+2;i++){
            Arrays.fill(dp[i],-1);
        }
        return coins( 1,n,dp,  arr);
    }
    
    static int coins(int i, int j, int dp [][], int arr []){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int max=Integer.MIN_VALUE;
        for(int idx=i;idx<=j;idx++){
           int cost =arr[i-1] * arr[idx] * arr[j+1] + coins(i, idx -1, dp, arr) + coins(idx +1, j, dp, arr );
           max=Math.max(cost,max);
        }
        return dp[i][j]=max;
    }



}

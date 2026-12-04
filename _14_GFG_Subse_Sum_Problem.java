import java.util.*;
public class _14_GFG_Subse_Sum_Problem {
    public static void main(String[] args) {
        // Input: arr[] = [3, 34, 4, 12, 5, 2], sum = 9
        int arr[] = {3, 34, 4, 12, 5, 2};
        int target=9;

        System.out.println(isSubsetSum(arr, target)); // True;
    }


    static boolean subset(int idx, int n,int target, int dp [][],int [] arr){
         if(idx==n){
            if(target==0) return true;
            else return false;
         }

        if(dp[idx][target]!=-1) return (dp[idx][target]==1);
        boolean ans=false;
        boolean skip=subset(idx +1, n, target, dp,arr );
        if(target -arr[idx]<0) ans=skip;
        else {
         boolean pick = subset(idx +1, n, target-arr[idx], dp, arr);
         ans= pick || skip;
        }
        dp[idx][target]= (ans) ? 1:0 ;
        return ans;

     }

       static boolean isSubsetSum(int arr[], int sum) {
                  int n=arr.length;
                int dp [][]=new int [n][sum+1];
                for(int i=0;i<n;i++){
                  Arrays.fill(dp[i],-1);
                }

                return subset(0,n,sum,dp,arr);
       }


}



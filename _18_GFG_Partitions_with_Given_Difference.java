import java.util.*;
public class _18_GFG_Partitions_with_Given_Difference {

    public static void main(String[] args) {
        // Input: arr[] = [5, 2, 6, 4], diff = 3
        int arr[] = {5, 2, 6, 4};
        int diff=3;
        System.out.println(countPartitions(arr, diff));  // Ouput =1;
    }
  

    static final int MOD = 1000000007;

    static int countPartitions (int arr [], int diff){
        int n=arr.length;
        int total=0;
        for(int ele: arr) total+= ele;
        if(total-diff <0 || (total -diff) % 2 ==1) return 0;
        int target= (total -diff) /2;
        int dp [][]=new int [n][target +1];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return helper(n-1,target, dp, arr);
    }


    static int helper(int idx, int target, int dp [][], int arr []){
        if(idx==0){
            if(target ==0 && arr[0]==0 ) return 2;
            if(target ==0 || arr[0]== target) return 1;
            return 0;
        }

        if(dp[idx][target] !=-1) return dp[idx][target];
        int pick=0;
        if(arr[idx]<= target) pick=helper(idx -1, target -arr[idx], dp, arr);
        int skip= helper(idx -1, target , dp, arr);
        return dp[idx][target]=(int)(((long)pick + skip) % MOD);

    }

}



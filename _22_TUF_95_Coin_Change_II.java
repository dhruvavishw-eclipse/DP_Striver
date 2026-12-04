import java.util.*;
public class _22_TUF_95_Coin_Change_II {
    public static void main(String[] args) {
        // Input: coins = [2, 4,10], amount = 10
        int [] coins = {2, 4,10};
        int amount = 10;

        System.out.println(count(coins, amount));  // Output =4;
    }
   
     static final int MOD = 1000000007;

    public static int count(int[] coins, int amount) {
       int n=coins.length;
        int dp[] []=new int [n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
         int ans=(int) ways(n-1, amount, dp, coins);
         return ans;
    }


         public static long ways(int idx, int amount, int dp [][], int coins[]){
         if(idx==0){
             return amount % coins[0]==0 ?1 : 0;
         }
         if(dp[idx][amount]!=-1) return dp[idx][amount];
         long skip= ways(idx -1, amount, dp, coins);
         long pick=0;
         if(coins[idx]<=amount) pick =  ways(idx, amount- coins[idx], dp, coins);
         return dp[idx][amount]= (int)(((long)pick + skip) % MOD);
     }

}

Knapsack with Duplicate Items

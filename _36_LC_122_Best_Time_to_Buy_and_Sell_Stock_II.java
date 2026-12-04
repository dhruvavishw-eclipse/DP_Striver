import java.util.*;
public class _36_LC_122_Best_Time_to_Buy_and_Sell_Stock_II {
    public static void main(String[] args) {
        int[] prices = new int[]{7, 1, 5, 3, 6, 4};  // Output 7;

       System.out.println(maxProfit(prices));
    }
  
    public static int maxProfit(int[] prices) {
        int n=prices.length;
        int dp [][]=new int [n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return  mp(n, 0, 0, dp, prices);
    }

        public static int mp(int n, int idx,int buy, int dp [][], int prices []){
        if(idx==n) return 0;
        if(dp[idx][buy]!=-1) return dp[idx][buy];
        int profit=0;
        if(buy ==0){  // Here 0 meaning not buy, and can buy
            profit=Math.max( -prices[idx] + mp(n, idx+1, 1, dp, prices), mp(n, idx+1, 0, dp, prices));
        }
        else{  // Here else means 1 , that means buy and holding right now
            profit=Math.max( prices[idx] + mp(n, idx+1, 0, dp, prices), mp(n, idx+1, 1, dp, prices));
        }
        return dp[idx][buy]=profit;
    } 

}



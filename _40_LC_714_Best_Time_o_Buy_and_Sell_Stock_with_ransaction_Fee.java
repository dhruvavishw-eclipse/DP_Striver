import java.util.*;
public class _40_LC_714_Best_Time_o_Buy_and_Sell_Stock_with_ransaction_Fee {
    public static void main(String[] args) {
        int[] prices = new int[]{1, 3, 2, 8, 4, 9};
        int fee = 2;

        System.out.println(maxProfit(prices, fee));  // 8
    }
   

     public static int maxProfit(int[] prices, int fee) {
         int n=prices.length;
        int dp [][]=new int [n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return  mp(n, 0, 0,fee, dp, prices);
    }

        public static int mp(int n, int idx,int buy,int fee, int dp [][], int prices []){
        if(idx==n) return 0;
        if(dp[idx][buy]!=-1) return dp[idx][buy];
        int profit=0;
        if(buy ==0){  // Here 0 meaning not buy, and can buy
            profit=Math.max( -prices[idx] + mp(n, idx+1, 1,fee, dp, prices), mp(n, idx+1, 0,fee, dp, prices));
        }
        else{  // Here else means 1 , that means buy and holding right now
            profit=Math.max( prices[idx] -fee + mp(n, idx+1, 0,fee,  dp, prices), mp(n, idx+1, 1,fee, dp, prices));
        }
        return dp[idx][buy]=profit;
    } 


}



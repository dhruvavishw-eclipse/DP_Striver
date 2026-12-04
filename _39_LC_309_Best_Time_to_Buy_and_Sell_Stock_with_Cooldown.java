import java.util.*;
public class _39_LC_309_Best_Time_to_Buy_and_Sell_Stock_with_Cooldown {
    public static void main(String[] args) {
        int[] prices = new int[]{1, 2, 3, 0, 2};

        System.out.println(maxProfit(prices));
    }
  

    public static int maxProfit(int[] prices) {
        int n=prices.length;
        int dp [][]=new int [n][2];
        for(int i=0;i<n;i++){         
                Arrays.fill(dp[i],-1);   
        }
        return  mp(0, n, 0,  dp, prices);
    }

    public static int mp(int i,int n, int buy,  int dp [][], int [] prices){
        if(i>=n ) return 0;
        if(dp[i][buy]!=-1) return dp[i][buy];
        int profit=0;
        if(buy==0){
            profit=Math.max( - prices[i] + mp(i +1,n, 1, dp, prices),mp(i +1,n, 0, dp, prices));
        }
        else{
           profit=Math.max( prices[i] + mp(i +2,n, 0,  dp, prices),mp(i +1,n, 1, dp, prices));
        }                               //    ^ here +2 because after selling we have to wait for 1 day for new purchase
        return dp[i][buy]=profit;
    }

}




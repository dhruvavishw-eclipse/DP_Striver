import java.util.*;
public class _37_LC_123_Best_Time_to_Buy_and_Sell_Stock_III {
    public static void main(String[] args) {
        int[] prices = new int[]{3, 3, 5, 0, 0, 3, 1, 4};

        System.out.println(maxProfit(prices));  //6
    }
  
    public static int maxProfit(int[] prices) {
        int n=prices.length;
        int capacity =2;
        int dp [][][]=new int [n][2][capacity+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return  mp(n, 0, 0, capacity,dp, prices );
    }

    static int mp(int n, int idx,int buy, int capacity, int dp [] [][], int [] prices){
        if(idx==n || capacity==0) return 0;
        if(dp[idx][buy][capacity] !=-1) return dp [idx][buy][capacity];
        int profit=0;
        if(buy==0){
            profit=Math.max( -prices[idx] + mp(n, idx +1, 1, capacity,dp, prices ), mp(n, idx +1, 0, capacity,dp, prices ));
        }

        else{
            profit=Math.max( prices[idx] + mp(n, idx +1, 0, capacity -1,dp, prices ), mp(n, idx +1, 1, capacity,dp, prices ));
        }
        return dp[idx][buy] [capacity]=profit;
    }

}



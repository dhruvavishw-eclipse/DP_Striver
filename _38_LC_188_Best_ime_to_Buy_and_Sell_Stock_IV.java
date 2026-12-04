import java.util.*;
public class _38_LC_188_Best_ime_to_Buy_and_Sell_Stock_IV {
    public static void main(String[] args) {
        int k = 2;
        int[] prices = new int[]{3, 2, 6, 5, 0, 3};
        

    System.out.println(maxProfit(k, prices));  //  7
    }
  
     public static int maxProfit(int k, int[] prices) {
        int n=prices.length;
        int dp [][][]=new int [n][2][k+1];
        int capacity =2;
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return  mp(n, 0, 0, k,dp, prices );
    }
   

    static int mp(int n, int idx,int buy, int k, int dp [] [][], int [] prices){
        if(idx==n || k==0) return 0;
        if(dp[idx][buy][k] !=-1) return dp [idx][buy][k];
        int profit=0;
        if(buy==0){
            profit=Math.max( -prices[idx] + mp(n, idx +1, 1, k,dp, prices ), mp(n, idx +1, 0, k,dp, prices ));
        }

        else{
            profit=Math.max( prices[idx] + mp(n, idx +1, 0, k -1,dp, prices ), mp(n, idx +1, 1, k,dp, prices ));
        }
        return dp[idx][buy] [k]=profit;
    }



}



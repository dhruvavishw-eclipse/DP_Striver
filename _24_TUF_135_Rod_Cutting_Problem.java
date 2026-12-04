import java.util.*;
public class _24_TUF_135_Rod_Cutting_Problem {
    public static void main(String[] args) {
        // Input: price = [1, 6, 8, 9, 10, 19, 7, 20], N = 8
        int price [] = {1, 6, 8, 9, 10, 19, 7, 20};
        int n = 8;

        System.out.println(RodCutting(price, n));  // 25
    }


        public static int RodCutting(int price[], int n) {
         int dp [][]=new int [n][n+1];
     for(int i=0;i<n;i++){
         Arrays.fill(dp[i],-1);
     }
     
     return rod(n-1, n, dp ,price);
    }

        static int rod(int idx,int n, int dp [][], int price[]){
        if(idx==0){
            return n* price[0];
        }
        if(dp[idx][n]!=-1) return dp[idx][n];
        int skip=rod(idx -1, n, dp, price);
        int pick=Integer.MIN_VALUE;
        int length=idx +1;
        if(length<=n) pick= price [idx] + rod(idx, n-length, dp, price);
        return dp[idx][n]=Math.max(pick,skip);
    }
    

}

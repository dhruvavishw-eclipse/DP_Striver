import java.util.*;
public class _19_GFG_Knapsack_Problem {
    public static void main(String[] args) {
        // Input: W = 4, val[] = [1, 2, 3], wt[] = [4, 5, 1]
        int W = 4;
        int val[] = {1, 2, 3};
        int  wt[] = {4, 5, 1};

        System.out.println(knapsack(W, val, wt));  // Output =3;
    }


        public static int knapsack(int W, int val[], int wt[]) {
       int n=val.length;
       int dp [][]=new int [n][W+1];
       for(int i=0;i<n;i++){
           Arrays.fill(dp[i],-1);
       }
       return solution(0,W,val,wt,dp);
        
    }
    
    static int solution(int idx, int W, int val [],int wt[],int dp [][]){
       if(idx==val.length) return 0;
       
       if(dp[idx][W]!=-1) return dp[idx][W];
       int skip=solution(idx +1, W, val, wt, dp);
       int pick=Integer.MIN_VALUE;
       if(wt[idx]<=W){
           pick=val [idx] + solution(idx+1, W-wt[idx], val, wt, dp);
       }
       return dp[idx][W]=Math.max(pick,skip);
    }

}


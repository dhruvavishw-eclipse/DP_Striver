import java.util.*;
public class _32_TUF_227_Distinct_Subsequence {
    public static void main(String RCB []){
        //   Input: s = "babgbag", t = "bag"
         String s = "babgbag";
         String t = "bag";

         System.out.println(distinctSubsequences(s, t));  // 5
    }
  
     static final long MOD = 1000000007L;
    public static int distinctSubsequences(String s, String t) {
        StringBuilder a=new StringBuilder (s);
        StringBuilder b=new StringBuilder (t);
        int m= a.length();
        int n=b.length();
        long dp [][]=new long [m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }

        int ans=(int) num(m -1, n-1, a,b,dp);
        return ans;
    }
  
    static long num(int i, int j,   StringBuilder a,   StringBuilder b, long dp [][]){
       if(j<0) return 1;
       if(i<0) return 0;
       if(dp[i][j]!=-1) return dp[i][j];
       if(a.charAt(i)==b.charAt(j)){
        return dp[i][j]= (num(i -1, j-1, a,b,dp) + num(i -1, j, a,b,dp)) %MOD;
       }
       else return dp[i][j]= num(i -1, j, a,b,dp);
   }


}



72. Edit Distance
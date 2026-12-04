import java.util.*;
public class _28_LC_515_Longest_Palindromic_Subsequence {
    public static void main(String[] args) {
        String s = "bbbab";

        System.out.println(longestPalindromeSubseq(s));  // 4
    }

    
     public static int longestPalindromeSubseq(String s) {
        StringBuilder sb=new StringBuilder(s);
        StringBuilder rev=new StringBuilder(s).reverse();
        int m=sb.length();
        int n=rev.length();
        int [][] dp=new int [m][n];
       for(int i=0;i<m;i++)
          for(int j=0;j<n;j++) dp[i][j]=-1;
        

         return lPS(m-1,n-1,rev,sb,dp);
    }


        public static int lPS(int i,int j,StringBuilder rev,StringBuilder sb ,int dp [][]){
      if(i<0 || j<0) return 0;
      if(dp[i][j]!=-1) return dp[i][j];
      if(sb.charAt(i)==rev.charAt(j)) return dp[i][j]=1+lPS(i-1,j-1,rev,sb, dp);
      else{
        return dp[i][j]=Math.max(lPS(i-1,j,rev,sb ,dp),lPS(i,j-1,rev,sb,dp));
      }
    }

}






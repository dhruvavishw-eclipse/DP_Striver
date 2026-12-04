import java.util.*;
public class _27_GFG_Longest_Common_Substring {
    public static void main(String[] args) {
        // Input: s1 = "ABCDGH", s2 = "ACDGHR"
        String s1 = "ABCDGH";
        String s2 = "ACDGHR";


        System.out.println(longCommSubstr(s1, s2));  // 4
    }

      public static int longCommSubstr(String s1, String s2) {
        // This is Tabulation
       int m=s1.length();
       int n=s2.length();
           int dp[][]=new int [m+1][n+1];
       int max=0;
       
      for(int i=1;i<=m;i++){
          for(int j=1;j<=n;j++){
              if(s1.charAt(i-1)==s2.charAt(j-1))
              dp[i][j] = 1+ dp[i-1][j-1];
              else{
                  dp[i][j]=0;
              }
                  max=Math.max(max,dp[i][j]);
          }
        
    }
    return max;    
 }

   
    
        static int ans;
    public static int longestCommonSubstr(String str1, String str2) {
        ans=0;
     StringBuilder a= new StringBuilder(str1);
     StringBuilder b= new StringBuilder(str2);
     int m=a.length();
     int n=b.length();
     int dp [][]=new int [m][n];

     for(int i=0;i<m;i++){
        Arrays.fill(dp[i],-1);
     }
        
      for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            substring( i, j, a, b, dp);
        
        }
      }
      return ans;

    }

    public static int substring(int i,int j, StringBuilder a,  StringBuilder b, int dp [][] ){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(a.charAt(i)==b.charAt(j))  dp[i][j]= 1+ substring( i-1, j-1,a, b, dp);
        else  dp[i][j]=0;
        ans=Math.max(ans,dp[i][j]);
        return dp[i][j];
    }
     

}


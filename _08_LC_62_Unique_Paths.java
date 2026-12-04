import java.util.*;
public class _08_LC_62_Unique_Paths {
    public static void main(String[] args) {
        int m=3;
        int n=7;

        System.out.println(uniquePaths(m, n));

    }

    public static int paths(int i,int j,int m,int n,int dp [][]){
      if(i>=m || j>=n) return 0;
      if(i==m-1 && j==n-1) return 1;
     if(dp[i][j]!=-1) return dp[i][j];
     return dp[i][j]= paths(i+1,j,m,n,dp) +paths(i,j+1,m,n,dp);
    } 

    public static int uniquePaths(int m, int n) {
      int dp[] []=new int [m][n];
    for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            dp[i][j]=-1;
        }
      }
        return paths(0,0,m,n,dp);
    }

}


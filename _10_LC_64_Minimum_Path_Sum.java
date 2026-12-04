import java.util.*;
public class _10_LC_64_Minimum_Path_Sum {
    public static void main(String[] args) {
        // grid = [[1,3,1],[1,5,1],[4,2,1]]
        int [][] grid = {{1,3,1},{1,5,1},{4,2,1}};

        System.out.println(minPathSum(grid)); // Output =7;

    }

    public static int minPathSum(int[][] grid){
    int r=grid.length;
    int c=grid[0].length;
    int dp[][]=new int [r][c];
  for(int i=0;i<r;i++){
    for(int j=0;j<c;j++){
        dp[i][j]=-1;
    }
  }

    return sum(grid,r,c,0,0,dp);
   }


    public static int sum(int [][]grid,int r,int c,int cR,int cC,int dp [][]){
      if(cR >= r || cC >= c) return Integer.MAX_VALUE;
      if(cR ==r-1 && cC == c-1) return dp[cR][cC] =grid[cR][cC];
      if(dp[cR][cC]!=-1) return dp[cR][cC];
      return dp[cR][cC]= grid[cR][cC] + Math.min(sum(grid,r,c,cR +1,cC,dp),sum(grid,r,c,cR,cC+1,dp));
   }

}



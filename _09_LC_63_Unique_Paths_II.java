import java.util.Arrays;

public class _09_LC_63_Unique_Paths_II {
    public static void main(String[] args) {
        // Input: grid[][] = [[0, 0, 0], [0, 1, 0], [0, 0, 0]]
        int grid[][] = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};

       System.out.println(uniquePaths(grid));
    }



      public static int uniquePaths(int[][] grid) {
     int m=grid.length;
     int n=grid[0].length;
     int dp [][]=new int [m][n];
     
     for(int i=0;i<m;i++){
         Arrays.fill(dp[i],-1);
     }
    return paths(m-1, n-1, grid, dp);
}


   public static int paths(int i,int j,int[][] grid,int dp [][]){
       if(i>=0 && j>=0  && grid[i][j] ==1) return 0;
       if(i<0 || j<0) return 0;
       if(i==0 && j==0) return 1;
       if(dp[i][j]!=-1) return dp[i][j];
       return dp[i][j]= paths(i-1, j, grid, dp) + paths(i, j -1, grid, dp);
       
   }
   

}

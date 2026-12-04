import java.util.*;
public class _12_LC_931_Minimum_Falling_Path_Sum {
    public static void main(String[] args) {
        // Input: matrix = [[2,1,3],[6,5,4],[7,8,9]]
        int [][] matrix = {{2,1,3},{6,5,4},{7,8,9}};

        System.out.println(minFallingPathSum(matrix));
    }

    public static int minFallingPathSum(int[][] matrix) {
       int m=matrix.length;
       int n=matrix[0].length;
       int dp [][]=new int [m][n];
       for(int i=0;i<m;i++){
        Arrays.fill(dp[i],Integer.MAX_VALUE);  //Integer.MAX_VALUE
       }
       int ans= Integer.MAX_VALUE;

      for(int j=0;j<n;j++){
        ans=Math.min(ans,sum( 0, j, m, n, dp ,matrix));
      }

       return  ans;
    }
  

    static int sum(int i,int j,int m, int n,int dp [][] ,int matrix [][]){
        if(j < 0 || j>= n) return Integer.MAX_VALUE ;
        if(i == m-1 ) return matrix[i][j];
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];
        int down = sum( i +1 , j, m, n, dp ,matrix);
        int left = sum( i +1, j -1, m, n, dp ,matrix);
        int right = sum( i +1, j +1, m, n, dp ,matrix);
        int minPath= Math.min(down,Math.min(left,right));
         if(minPath==Integer.MAX_VALUE){
           dp[i][j]=Integer.MAX_VALUE;
         }    

         return dp[i][j]= matrix[i][j] + minPath;
            
    }

}


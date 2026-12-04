import java.util.*;
public class _11_LC_120_Triangle {
    public static void main(String[] args) {
        // Input: triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
       List<List<Integer>> triangle = new List<List<Integer>>(Arrays.asList(new List(Arrays.asList(2)))
                                                                               ( new List(Arrays.asList(2)))                      ) 
        
       


    }

     public static int minimumTotal(List<List<Integer>> triangle) {
     int n =triangle.size();
       int dp [][]=new int [n][n];
       
       for(int i=0;i<n;i++){
           Arrays.fill(dp[i],Integer.MIN_VALUE);
       }
       
       return sum(0,0,n,dp,triangle);
    }
  
     static int sum(int i, int j, int n,int dp [][],List<List<Integer>> triangle ){
            if(i == n-1) return triangle.get(n-1).get(j);
            if(dp[i][j]!=Integer.MIN_VALUE) return dp[i][j];
            return dp[i][j]= triangle.get(i).get(j) + Math.min(sum(i+1,j,n,dp,triangle),sum(i+1,j+1,n,dp,triangle));
        }


}

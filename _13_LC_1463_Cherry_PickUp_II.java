import java.util.*;
public class _13_LC_1463_Cherry_PickUp_II {
    public static void main(String[] args) {
        // Input: grid = [[3,1,1],[2,5,1],[1,5,5],[2,1,1]]
        int [][] grid = {{3,1,1},{2,5,1},{1,5,5},{2,1,1}};

        System.out.println(cherryPickup(grid));  // Output =24
    }

    public static int cherryPickup(int[][] matrix) {
       int r=matrix.length;
       int c=matrix[0].length;
       int dp [][][]=new int [r][c][c];
       for(int i=0;i<r;i++){
         for(int j=0;j<c;j++){
            Arrays.fill(dp[i][j],-1);
         }
       }
       return pick( 0, 0, c-1, r, c, dp , matrix);

    }


   public static int pick(int i,int j1, int j2, int r, int c, int dp [][][], int matrix[][] ){
      if(j1 <0 || j1>c-1 || j2<0 || j2>c-1) return Integer.MIN_VALUE;

      if(i==r-1){
        if(j1==j2) return matrix[i][j2];
        else return matrix [i][j1] + matrix[i][j2];
    }
      if(dp[i][j1][j2]!=-1) return dp[i][j1][j2];
     
     int max=Integer.MIN_VALUE;

     for(int dj1=-1; dj1 <2; dj1++){
         for(int dj2 =-1; dj2 <2; dj2++){
            int value=0;
            if(j1==j2) value =matrix[i][j2];
            else value=matrix [i][j1] + matrix[i][j2];
            value+= pick(i+1 , j1 + dj1, j2 + dj2, r, c, dp ,matrix);
            max=Math.max(max,value);
         }
     }
        return dp[i][j1][j2]=max;
      
   }

}

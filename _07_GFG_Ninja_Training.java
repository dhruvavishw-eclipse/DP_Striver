import java.util.*;
public class _07_GFG_Ninja_Training {
    public static void main(String[] args) {
        // Input: mat[][] = [[2, 5, 3], [6, 4, 1], [3, 7, 2], [4, 4, 9]]
        int mat[][] = {{2, 5, 3}, {6, 4, 1}, {3, 7, 2}, {4, 4, 9}};

        System.out.println(maximumPoints(mat));  // Output 27;
    }

     public static  int maximumPoints(int mat[][]) {
       int n=mat.length;
       int dp [][]=new int [n][4];
       for(int i=0;i<n;i++){
          Arrays.fill(dp[i],-1);
       }
        return points(n-1,3,mat,dp);
    }
    
    static int points(int day ,int last,int mat[][], int dp [][]){
        if(day==0) {
        int max=0;
        for(int task=0;task<3;task++){
            if(task!= last){
                max=Math.max(max,mat[0][task]);
            }
        }
        return max;
    }
    
    if(dp[day][last]!=-1) return dp[day][last];
    int max=0;
        
        for(int task=0;task<3;task++){
            if(task != last){
                int point= mat[day][task] + points(day -1,task,mat,dp);
                max=Math.max(point,max);
            }
        }
        return dp[day][last]=max;
        
    }

}

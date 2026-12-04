import java.util.*;
public class _48_TUF_197_Matrix_chain_multiplication {
    public static void main(String[] args) {
        // Input : nums = [10, 15, 20, 25]
        int [] nums = {10, 15, 20, 25};

        System.out.println(matrixMultiplication(nums));  // 8000
    }
  

    public static int matrixMultiplication(int[] nums) {
     int n=nums.length;
     int dp [][]=new int [n-1][n-1];
     for(int i=0;i<n-1;i++){
        Arrays.fill(dp[i],-1) ;
     }

     return mcm(0,n-2,nums,dp);

    }
    
    static int mcm(int i,int j,int arr [], int dp [][]){
        if(i==j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int minCost=Integer.MAX_VALUE;
        
        for(int k=i;k<j;k++){
            int x= arr[i] * arr[j+1] * arr[k+1];
            int total=mcm(i,k,arr,dp) + mcm(k+1,j,arr,dp) +x ;
            minCost=Math.min(minCost,total);
        }
            return dp[i][j]=minCost;
       
    }

}




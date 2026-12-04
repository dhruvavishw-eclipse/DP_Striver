import java.util.*;
public class _23_GFG_Knapsack_with_Duplicate_Items {
    public static void main(String[] args) {
        
//         Given a set of item whose weights and values are represented by wt[] and val[] respectively. Also given a knapsack with a weight limit capacity. The task is to fill the knapsack in such a way that we get the maximum profit. 

// Note:  Each item can be taken any number of times.

// Examples:

// Input: val[] = [1, 1], wt[] = [2, 1], capacity = 3
// Output: 3
// Explanation: The optimal choice is to pick the 2nd element 3 times.
// Input: val[] = [10, 40, 50, 70], wt[] = [1, 3, 4, 5], capacity = 8
// Output: 110
// Explanation: The optimal choice is to pick the 2nd element and the 4th element.

//   Input: val[] = [10, 40, 50, 70], wt[] = [1, 3, 4, 5], 
    int  val[] = {10, 40, 50, 70};
    int  wt[] = {1, 3, 4, 5};
    int capacity=8;

    System.out.println(knapSack(val, wt, capacity));  // Output=110;

    }
  
      public static  int knapSack(int val[], int wt[], int capacity) {
       int n=val.length;
       int dp [][]=new int [n][capacity+1];
       for(int i=0;i<n;i++){
           Arrays.fill(dp[i],-1);
       }
        return items(n -1, capacity, dp , val ,wt);
    }
    
    
    public static int items(int idx, int capacity, int dp [][] ,int val [], int wt []){
        if(idx==0){
           return (capacity / wt[0]) * val[0];
           
        }
        if(dp[idx][capacity] !=-1) return dp[idx][capacity];
        int skip=items(idx -1, capacity, dp , val ,wt);
        int pick= Integer.MIN_VALUE;
        if(wt[idx]<=capacity) pick = val[idx] + items(idx , capacity - wt[idx], dp , val ,wt);
        return dp[idx][capacity] = Math.max(skip,pick);
    }
    
    

}
1547. Minimum Cost to Cut a Stick
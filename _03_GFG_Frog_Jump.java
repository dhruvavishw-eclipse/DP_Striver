import java.util.Arrays;

public class _03_GFG_Frog_Jump {
    public static void main(String[] args) {
        // Input: heights[] = [30, 20, 50, 10, 40]
        
         int heights[] = {30, 20, 50, 10, 40};


        System.out.println(minCost(heights));  // Output: 30
    }

    static int minCost(int[] height) {
        int n=height.length;
    int [] dp=new int [n+1];
     Arrays.fill(dp,-1);
        return cost(n-1,height,dp);
    }
    
    static int cost(int idx,int [] height, int dp []){
        if(idx==0) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int one= cost(idx-1, height,dp) + Math.abs(height[idx]-height[idx-1]);
        int two=Integer.MAX_VALUE;
        if(idx>1) two=cost(idx-2,height,dp) + Math.abs(height[idx]-height[idx-2]);
        return dp[idx]=Math.min(one ,two);
    }

}

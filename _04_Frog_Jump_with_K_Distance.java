import java.util.*;
public class _04_Frog_Jump_with_K_Distance {
    public static void main(String[] args) {
        
        // Input: heights = [15, 4, 1, 14, 15], k = 3       
           int [] heights = {15, 4, 1, 14, 15};
           int k = 3;

           System.out.println(frogJump(heights, k)); // Output: 2
    }

     public static int frogJump(int[] heights, int k) {

        int n = heights.length;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return jump(heights, k, n - 1, dp);
    }

    static int jump(int[] heights, int k, int n, int[] dp) {

        if(n == 0) return 0;

        if(dp[n] != -1) return dp[n];

        int minStep = Integer.MAX_VALUE;

        for(int j = 1; j <= k; j++) {

            if(n - j >= 0) {

                int sum = jump(heights, k, n - j, dp)
                        + Math.abs(heights[n] - heights[n-j]);

                minStep = Math.min(sum, minStep);
            }
        }

        return dp[n] = minStep;
    }

}

    
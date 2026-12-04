
public class _02_LC_70_Climbing_Stairs {
    public static void main(String[] args) {
        int n=3;
        
        System.out.println(climbStairs(n));
    }

    static int dp [];

    public static int ways(int n){
      if(n==0) return 1;
      if(n==1) return 1;
      if(dp[n]!=0) return dp[n];
      return dp[n]= ways(n-1) + ways(n-2);
    }

    public static int climbStairs(int n) {
        dp=new int[n+1];
      
        return ways(n);
    }

}

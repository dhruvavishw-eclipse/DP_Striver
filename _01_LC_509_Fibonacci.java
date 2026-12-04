import java.util.*;
public class _01_LC_509_Fibonacci {

    static int [] dp;

    public static void main(String[] args) {
        int n=6;
    //     dp=new int [n+1];
    //     Arrays.fill(dp,-1);
    //    System.out.println(fib(n));  // Recursive DP

    // System.out.println(fib1(n));

    System.out.println(fib2(n));
       
    }
     

    public static int fib(int n){
     if(n<=1) return n;
     if(dp[n]!=-1) return dp[n];
     return dp[n] =fib(n-1) + fib(n-2);
  }

      public static int fib1(int n){
      dp=new int [n+1];
      if(n>=1)  dp[1]=1;

      for(int i=2;i<=n;i++){
        dp[i]=dp[i-1] + dp[i-2];
      }
      return dp[n];
  }


    public static int fib2(int n){
        // SPACE OPTIMIZATION
       if(n<=1) return n;
       dp=new int [3];
       dp[0]=0;
       dp[1]=1;
       for(int i=2;i<=n;i++){
        dp[2]= dp[0] + dp[1];
         dp[0]=dp[1];
         dp[1]=dp[2];
       }
       return dp[2];
     }



}

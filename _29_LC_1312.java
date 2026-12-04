import java.util.*;
public class _29_LC_1312 {
    public static void main(String RCB []){
    //   Input: s = "leetcode"
        String s = "leetcode";

        System.out.println(minInsertions(s));  // 5

    }


     public static  int minInsertions(String s) {
      StringBuilder a=new StringBuilder(s);
      StringBuilder rev=new StringBuilder(s).reverse();
      int m=a.length();
      int n=rev.length();
      int dp [][]=new int [m][n];
      
      for(int i=0;i<m;i++){
        Arrays.fill(dp[i],-1);
      }
      int ans= palindrom(m-1,n-1,a, rev,dp);
      return m-ans;
    }
  
  static int palindrom(int i, int j, StringBuilder a,  StringBuilder rev,int dp [][] ){
       if(i< 0 || j<0) return 0;
       if(dp[i][j]!=-1) return dp[i][j];
       if(a.charAt(i)==rev.charAt(j)) return dp[i][j]= 1+ palindrom(i-1,j-1,a, rev,dp);
       else return dp [i][j]= Math.max(palindrom(i-1,j,a, rev,dp),palindrom(i,j-1,a, rev,dp));
  }

}




import java.util.*;
public class _30_LC_583_Delete_Operation_for_two_Strings {
    public static void main(String RCB []){
    //  Input: str1 = "kitten", str2 = "sitting"
     String str1 = "kitten";
     String str2 = "sitting";
 
     System.out.println(minOperations(str1, str2)); //  5

    }
   
     public static int minOperations(String str1, String str2) {
        StringBuilder a=new StringBuilder(str1);
        StringBuilder b=new StringBuilder(str2);
        int m=a.length();
        int n=b.length();
        int dp [][]=new int [m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
       int x=minOp(m-1, n-1, a, b, dp);
       int y= m-x;
       int z= n-x;
       return y+z;

    }

   static int minOp(int i,int j, StringBuilder a, StringBuilder b, int dp [][]){
      if(i< 0 || j< 0) return 0;
      if(dp[i][j]!=-1) return dp[i][j];
      if(a.charAt(i)==b.charAt(j)) return dp[i][j]= 1 + minOp(i-1, j-1, a, b, dp);
      else return dp[i][j]=Math.max(minOp(i-1, j, a, b, dp),minOp(i, j-1, a, b, dp));
   }


}

import java.util.*;
public class _34_LC_44_Wildcard_Matching {
    public static void main(String RCB []){
     String s = "cb";
     String p = "?a";     

      System.out.println(isMatch(s, p));
    }
 
    public static boolean isMatch(String s, String p) {
        StringBuilder a=new StringBuilder (s);
        StringBuilder b=new StringBuilder (p);
        int m=a.length();
        int n=b.length();
        int dp [][]=new int [m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }   
        return match(m-1,n-1, a, b, dp);
    }
   

    static boolean match(int i, int j, StringBuilder a, StringBuilder b, int dp [][]){
           if(i<0 && j<0) return true;
           if(j<0 && i>=0) return false;
           if(i < 0 && j >= 0) {
              for(int k = 0; k <= j; k++) {
                   if(b.charAt(k) != '*') return false;
                    }
                return true;
            }
           if(dp[i][j]!=-1) return  dp[i][j]==1;
           boolean ans;
           if(a.charAt(i)==b.charAt(j) || b.charAt(j)=='?')  ans=  match(i-1, j-1, a, b, dp);
           else if(b.charAt(j)=='*') {
             boolean empty=  match(i, j-1, a, b, dp);
             boolean consume=match(i-1, j, a, b, dp);
             ans= empty || consume;
           }
           else ans=false;
           dp[i][j]= ans ? 1:0;
           return ans;
    }

}


